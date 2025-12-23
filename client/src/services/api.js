import axios from "axios";

const API = axios.create({
  baseURL: "http://localhost:3000/api"
});

export const fetchSeats = async (showId) => {
  const res = await API.get(`/seats/${showId}`);
  return res.data;
};

export const holdSeat = async (showId, seatNumber) => {
  const res = await API.post("/hold", {
    showId,
    seatNumber
  });
  return res.data;
};

export const confirmSeat = async (showId, seatNumber) => {
  const res = await API.post("/confirm", {
    showId,
    seatNumber
  });
  return res.data;
};
