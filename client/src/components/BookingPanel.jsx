import { useEffect, useState } from "react";
import { confirmSeat } from "../services/api";
export default function BookingPanel({ booking, showId, clearBooking }) {
  if (!booking) return null;

  const handleConfirm = async () => {
    await confirmSeat(showId, booking.seatNumber);
    clearBooking();
  };

  return (
    <div className="booking-panel">
      <h3>Seat Held: {booking.seatNumber}</h3>
      <button onClick={handleConfirm}>Confirm Payment</button>
    </div>
  );
}
