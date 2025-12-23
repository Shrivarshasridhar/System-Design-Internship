package Systemdesignnew.LLD.ParkingLot;
import java.util.*;
public class Floor {
    List<ParkingSpot> spotsOnThatFloor;
    int floorNumber;
    public Floor(int floorNumber,List<ParkingSpot> spots){
        this.floorNumber = floorNumber;
        this.spotsOnThatFloor = spots;
    }
   public ParkingSpot findAvailableSpot(VehicleType vehicleType){
        for(ParkingSpot spot:spotsOnThatFloor){
            if(spot.canFit(VehicleFactory.createVehicle("TN320112",vehicleType)) && spot.isAvailable){
                return spot;
            }
        }
        return null;
   }

}
