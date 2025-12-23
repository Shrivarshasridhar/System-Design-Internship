import pool from "../db/index.js";

/**
 * Seat expiry cron job
 * - Releases HELD seats after TTL
 * - Syncs DB with Redis TTL reality
 * - Emits websocket updates
 */

const TTL_SECONDS = 60;        // must match Redis TTL
const CRON_INTERVAL = 5000;   // run every 5 seconds

export const startSeatExpiryJob = (io) => {
  console.log("Seat expiry cron job started");

  setInterval(async () => {
    try {
      // Find and release expired HELD seats
      const result = await pool.query(
        `
        UPDATE seats
        SET status = 'AVAILABLE',
            held_at = NULL
        WHERE status = 'HELD'
          AND held_at IS NOT NULL
          AND held_at < NOW() - INTERVAL '1 minute'
        RETURNING seat_number;
        `
      );

      // Notify all clients in real time
      if (result.rows.length > 0) {
        result.rows.forEach((row) => {
          io.emit("seat_update", {
            seatNumber: row.seat_number,
            status: "AVAILABLE"
          });
        });

        console.log(
          "Expired seats released:",
          result.rows.map(r => r.seat_number)
        );
      }
    } catch (err) {
      console.error("Seat expiry job error:", err.message);
    }
  }, CRON_INTERVAL);
};
