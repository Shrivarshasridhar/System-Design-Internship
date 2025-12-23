import pool from "../db/index.js";
import redis from "../redis/index.js";
import { SEAT_STATUS, REDIS } from "../config/constants.js";

/**
 * Fetch seats for a show (DB = source of truth)
 */
export async function getSeats(showId) {
  const result = await pool.query(
    `
    SELECT seat_number, status
    FROM seats
    WHERE show_id = $1
    ORDER BY seat_number
    `,
    [showId]
  );

  return result.rows;
}

/**
 * Hold a seat
 * - Acquire Redis lock (TTL)
 * - Validate DB state
 * - Update DB with HELD + held_at
 */
export async function holdSeat({ showId, seatNumber }) {
  const lockKey = `${REDIS.SEAT_LOCK_PREFIX}:${showId}:${seatNumber}`;

  // 1️⃣ Acquire Redis lock
  const locked = await redis.set(
    lockKey,
    "LOCKED",
    "NX",
    "EX",
    REDIS.TTL_SECONDS
  );

  if (!locked) {
    throw new Error("SEAT_ALREADY_LOCKED");
  }

  // 2️⃣ Check DB state
  const seat = await pool.query(
    `
    SELECT status
    FROM seats
    WHERE show_id = $1 AND seat_number = $2
    `,
    [showId, seatNumber]
  );

  if (!seat.rows.length || seat.rows[0].status !== SEAT_STATUS.AVAILABLE) {
    await redis.del(lockKey);
    throw new Error("SEAT_NOT_AVAILABLE");
  }

  // 3️⃣ Update DB
  await pool.query(
    `
    UPDATE seats
    SET status = $1,
        held_at = NOW()
    WHERE show_id = $2 AND seat_number = $3
    `,
    [SEAT_STATUS.HELD, showId, seatNumber]
  );

  return {
    bookingId: `${seatNumber}-${Date.now()}`
  };
}

/**
 * Confirm booking
 * - Validate Redis lock
 * - Update DB to BOOKED
 * - Clear Redis lock
 */
export async function confirmSeat({ showId, seatNumber }) {
  const lockKey = `${REDIS.SEAT_LOCK_PREFIX}:${showId}:${seatNumber}`;

  // 1️⃣ Validate Redis lock
  const lock = await redis.get(lockKey);
  if (!lock) {
    throw new Error("HOLD_EXPIRED");
  }

  // 2️⃣ Update DB
  await pool.query(
    `
    UPDATE seats
    SET status = $1,
        held_at = NULL
    WHERE show_id = $2 AND seat_number = $3
    `,
    [SEAT_STATUS.BOOKED, showId, seatNumber]
  );

  // 3️⃣ Clear Redis lock
  await redis.del(lockKey);

  return { success: true };
}
