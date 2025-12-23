import { useEffect, useState } from "react";
import Seat from "./Seat";
import socket from "../services/socket";
import { fetchSeats, holdSeat } from "../services/api";

export default function SeatGrid({ showId, setBooking }) {
  const [seats, setSeats] = useState([]);

 useEffect(() => {
  const loadSeats = async () => {
    const data = await fetchSeats(showId);
    setSeats(data);
  };

  loadSeats();

  const onUpdate = () => {
    loadSeats(); // 🔥 DB is truth
  };

  socket.on("seat_update", onUpdate);

  return () => socket.off("seat_update", onUpdate);
}, [showId]);

  // 🔥 Socket real-time updates
  useEffect(() => {
    const handler = ({ seatNumber, status }) => {
      setSeats((prev) =>
        prev.map((seat) =>
          seat.seat_number === seatNumber
            ? { ...seat, status }
            : seat
        )
      );
    };

    socket.on("seat_update", handler);

    return () => {
      socket.off("seat_update", handler);
    };
  }, []);

  const handleSeatClick = async (seatNumber) => {
    try {
      const res = await holdSeat(showId, seatNumber);

      if (res.bookingId) {
        setBooking({
          bookingId: res.bookingId,
          seatNumber
        });
      } else {
        alert(res.message || "Seat unavailable");
      }
    } catch (err) {
      alert("Seat unavailable");
    }
  };

  return (
    <div className="seat-grid">
      {seats.map((seat) => (
        <Seat
          key={seat.seat_number}
          seat={seat}
          onClick={handleSeatClick}
        />
      ))}
    </div>
  );
}
