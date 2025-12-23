package Systemdesignnew.LLD.ParkingLot;
import java.util.*;
public class Parkinglot {
    int id=1;
   List<Floor> floors;
 private static Parkinglot instance;
 private Parkinglot(List<Floor> f){
    this.floors=f;
 }
 public static Parkinglot getInstance(List<Floor>f){
    if(instance==null){
        instance = new Parkinglot(f);
    }
    return instance;
   }
    public void setFloors(List<Floor> f){
     this.floors=f;
    }
   public Ticket parkVehicle(Vehicle vehicle){
    for(Floor floor:floors){
       
        ParkingSpot spot = floor.findAvailableSpot( vehicle.vehicleType );
        if(spot!=null){
            spot.assignVehicle(vehicle);
             return new Ticket(vehicle,id++,spot,floor.floorNumber);
        }
    }
    throw new RuntimeException("No Spot Available");
   }
   public void vacateSpot(Ticket ticket){
    ticket.spot.removeVehicle();
   }

}