import pkg from "pg";
const { Pool } = pkg;

const pool = new Pool({
  host: "localhost",
  user: "postgres",
  password: "postgres",      // 🔴 change if different
  database: "bookmyshow",
  port: 5432
});

pool.on("connect", () => {
  console.log("PostgreSQL connected");
});

export default pool;
