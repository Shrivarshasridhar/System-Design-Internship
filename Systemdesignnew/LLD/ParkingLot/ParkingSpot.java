package Systemdesignnew.LLD.ParkingLot;

public class ParkingSpot  {
    SpotType spottype;
    boolean isAvailable =true;
    Vehicle vehicle;
     int id;
    public ParkingSpot( int id,SpotType type) {
        this.id = id;
        this.spottype = type;
    }
    public boolean canFit(Vehicle vehicle){
        
         if(vehicle.vehicleType== VehicleType.FOUR_WHEELER && this.spottype==SpotType.FOUR_WHEELER_SPOT){
            return true;
        } else if(vehicle.vehicleType== VehicleType.TWO_WHEELER && this.spottype==SpotType.TWO_WHEELER_SPOT){
            return true;
        }
        return false;
    }
    public void assignVehicle(Vehicle vehicle){
        this.vehicle=vehicle;
        this.isAvailable=false;
    }
    public void removeVehicle(){
        this.vehicle=null;
        this.isAvailable=true;
    }

}
