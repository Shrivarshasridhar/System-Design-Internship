
package Systemdesignnew.LLD.ParkingLot;
import java.util.*;
public class Main {
    public static void main(String[] args) throws InterruptedException {
        List<ParkingSpot> spots = new ArrayList<>();
        spots.add(new ParkingSpot(1,SpotType.FOUR_WHEELER_SPOT));
        spots.add(new ParkingSpot(2,SpotType.TWO_WHEELER_SPOT));
        Floor floor1= new Floor(1,spots);
        Floor floor2= new Floor(2,spots);
        List<Floor> floors=new ArrayList<>();
        floors.add(floor1);
        floors.add(floor2);
        EntryGate entryGate = new EntryGate();
        entryGate.setFloors(floors);
        Vehicle vehicle = new Vehicle("KA-01-1234",VehicleType.TWO_WHEELER);
        Vehicle vehicle2 = new Vehicle("KA-01-1235",VehicleType.FOUR_WHEELER);
        Ticket ticket = entryGate.issueTicket(vehicle);
        Ticket ticket2=entryGate.issueTicket(vehicle2);
        System.out.println("Ticket Issued: "+ticket.id+" "+ticket.spot.id+" "+ticket.spot.spottype+" "+ticket.floor); 
        System.out.println("Ticket Issued: "+ticket2.id+" "+ticket2.spot.id+" "+ticket2.spot.spottype+" "+ticket2.floor);
        ExitGate exitGate = new ExitGate();
        PricingStratergy pricing = new MinutesPricing(5);
        double amount = exitGate.processPayment(ticket, pricing);
        double amount2 = exitGate.processPayment(ticket2, pricing);
        System.out.println("Payment Done: "+amount2);
        System.out.println("Payment Done: "+amount);
    }
}
