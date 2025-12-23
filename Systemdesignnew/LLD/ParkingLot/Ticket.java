package Systemdesignnew.LLD.ParkingLot;
 import java.util.*;
public class Ticket {
    Vehicle vehicle;
     long id;
     ParkingSpot spot;
     Date entryTime;
     int floor;
    public Ticket(Vehicle vehicle, long id, ParkingSpot spot, int floor) {
        this.vehicle = vehicle;
        this.id = id;
        this.spot = spot;
        this.entryTime = new Date();
        this.floor = floor;
    }
}
