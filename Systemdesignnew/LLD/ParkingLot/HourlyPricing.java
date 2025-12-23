package Systemdesignnew.LLD.ParkingLot;
import java .util.Date;
import java.util.concurrent.TimeUnit;
public class HourlyPricing  implements PricingStratergy{
    private long ratePerHour;
    public  HourlyPricing(long ratePerHour){
        this.ratePerHour=ratePerHour;
    }
    public long makePayment(Ticket ticket){
        long ms=new Date().getTime()-ticket.entryTime.getTime();
        long hours=TimeUnit.MILLISECONDS.toHours(ms);
        if(hours==0){
            hours=1;
        }
        return hours*ratePerHour;
    }
    
}
