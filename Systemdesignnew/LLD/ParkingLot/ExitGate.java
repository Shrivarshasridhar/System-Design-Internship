package Systemdesignnew.LLD.ParkingLot;
import java.util.ArrayList;
public class ExitGate {
    public double processPayment(Ticket ticket, PricingStratergy pricingStrategy){
        long amount=pricingStrategy.makePayment(ticket);
        Parkinglot.getInstance(new ArrayList<Floor>()).vacateSpot(ticket);
        return amount;
    }
}
