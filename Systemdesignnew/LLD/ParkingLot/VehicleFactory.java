package Systemdesignnew.LLD.ParkingLot;

public class VehicleFactory {
    public static Vehicle createVehicle(String numberPlate, VehicleType vehicleType) {
        switch (vehicleType) {
            case TWO_WHEELER:
                return new TwoWheeler(numberPlate);
            case FOUR_WHEELER:
                return new FourWheeler(numberPlate);
            default:
                return null;
        }
    }
}
