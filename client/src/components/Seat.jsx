export default function Seat({ seat, onClick }) {
  const disabled = seat.status !== "AVAILABLE";

  return (
    <button
      className={`seat ${seat.status.toLowerCase()}`}
      disabled={disabled}
      onClick={() => onClick(seat.seat_number)}
    >
      {seat.seat_number}
    </button>
  );
}
