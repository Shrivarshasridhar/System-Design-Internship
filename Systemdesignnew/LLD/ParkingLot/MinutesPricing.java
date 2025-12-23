package Systemdesignnew.LLD.ParkingLot;
import java .util.Date;
import java.util.concurrent.TimeUnit;
public class MinutesPricing implements PricingStratergy{
    private long ratePerMinute;
    public  MinutesPricing(long ratePerMinute){
        this.ratePerMinute=ratePerMinute;
    }
    public long makePayment(Ticket ticket){
        long ms=new Date().getTime()-ticket.entryTime.getTime();
        long minutes=TimeUnit.MILLISECONDS.toMinutes(ms);
        if(minutes==0){
            minutes=1;
        }
        return minutes*ratePerMinute;
    }

}
