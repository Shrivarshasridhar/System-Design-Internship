import express from "express";
import pool from "../db/index.js";
import redis from "../redis/index.js";

const router = express.Router();
const TTL = 60; // seconds

/**
 * GET seats — always from DB (source of truth)
 */
router.get("/seats/:showId", async (req, res) => {
  try {
    const { showId } = req.params;

    const result = await pool.query(
      `
      SELECT seat_number, status
      FROM seats
      WHERE show_id = $1
      ORDER BY seat_number
      `,
      [showId]
    );

    res.json(result.rows);
  } catch (err) {
    console.error("Fetch seats error:", err);
    res.status(500).json({ message: "Failed to fetch seats" });
  }
});

/**
 * HOLD seat — Redis lock + DB update (with held_at)
 */
router.post("/hold", async (req, res) => {
  const { showId, seatNumber } = req.body;
  const io = req.app.get("io");

  const lockKey = `seat_lock:${showId}:${seatNumber}`;

  try {
    // 1️⃣ Acquire Redis lock
    const locked = await redis.set(lockKey, "LOCKED", "NX", "EX", TTL);
    if (!locked) {
      return res.status(409).json({ message: "Seat already locked" });
    }

    // 2️⃣ Validate DB state
    const seat = await pool.query(
      `
      SELECT status
      FROM seats
      WHERE show_id = $1 AND seat_number = $2
      `,
      [showId, seatNumber]
    );

    if (!seat.rows.length || seat.rows[0].status !== "AVAILABLE") {
      await redis.del(lockKey);
      return res.status(409).json({ message: "Seat not available" });
    }

    // 3️⃣ Update DB (🔥 set held_at)
    await pool.query(
      `
      UPDATE seats
      SET status = 'HELD',
          held_at = NOW()
      WHERE show_id = $1 AND seat_number = $2
      `,
      [showId, seatNumber]
    );

    // 4️⃣ Notify all clients (signal only)
    io.emit("seat_update");

    res.json({ bookingId: `${seatNumber}-${Date.now()}` });

  } catch (err) {
    console.error("Hold error:", err);
    await redis.del(lockKey);
    res.status(500).json({ message: "Hold failed" });
  }
});

/**
 * CONFIRM booking — final DB write
 */
router.post("/confirm", async (req, res) => {
  const { showId, seatNumber } = req.body;
  const io = req.app.get("io");

  const lockKey = `seat_lock:${showId}:${seatNumber}`;

  try {
    // 1️⃣ Check Redis lock
    const lock = await redis.get(lockKey);
    if (!lock) {
      return res.status(400).json({ message: "Hold expired" });
    }

    // 2️⃣ Confirm booking in DB
    await pool.query(
      `
      UPDATE seats
      SET status = 'BOOKED',
          held_at = NULL
      WHERE show_id = $1 AND seat_number = $2
      `,
      [showId, seatNumber]
    );

    // 3️⃣ Clear Redis lock
    await redis.del(lockKey);

    // 4️⃣ Notify clients
    io.emit("seat_update");

    res.json({ message: "Seat booked" });

  } catch (err) {
    console.error("Confirm error:", err);
    res.status(500).json({ message: "Booking failed" });
  }
});

export default router;
