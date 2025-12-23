import http from "http";
import app from "./app.js";
import { initSocket } from "./websocket/socket.js";
import pool from "./db/index.js";
import { startSeatExpiryJob } from "./cron/seatExpiry.job.js";

const PORT = 3000;

// 1️⃣ Create HTTP server
const server = http.createServer(app);

// 2️⃣ Initialize Socket.IO
const io = initSocket(server);

// 3️⃣ Make io available to routes
app.set("io", io);

// 4️⃣ START CRON ONLY AFTER io EXISTS
startSeatExpiryJob(io);

// 5️⃣ Start server
server.listen(PORT, async () => {
  console.log(`Server running on http://localhost:${PORT}`);

  await pool.query("SELECT 1");
  console.log("DB test query successful");
});
