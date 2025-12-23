import { useState } from "react";
import SeatGrid from "../components/SeatGrid";
import BookingPanel from "../components/BookingPanel";

export default function ShowPage() {
  const [booking, setBooking] = useState(null);

  return (
    <div>
      <h1>Book My Show</h1>

      <SeatGrid
        showId="show1"   // 🔥 MUST match DB
        setBooking={setBooking}
      />

<BookingPanel
  booking={booking}
  showId="show1"
  clearBooking={() => setBooking(null)}
/>
    </div>
  );
}
