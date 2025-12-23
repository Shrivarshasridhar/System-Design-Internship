package Systemdesignnew.LLD.ParkingLot;
import java.util.*;
public class EntryGate {
 private  Parkinglot lot;
 public EntryGate(){
   this.lot = Parkinglot.getInstance(new ArrayList<Floor>());
 }
 public void setFloors(List<Floor>f){
   lot.setFloors(f);
 }
 public Ticket issueTicket(Vehicle vehicle){
   return lot.parkVehicle(vehicle);
 }
    
}
