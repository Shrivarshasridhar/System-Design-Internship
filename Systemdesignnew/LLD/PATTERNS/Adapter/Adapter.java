package Systemdesignnew.LLD.PATTERNS.Adapter;

public class Adapter {
    ThirdPartyEmailNotification thirdPartyEmailNotification;

    public Adapter(ThirdPartyEmailNotification thirdPartyEmailNotification) {
        this.thirdPartyEmailNotification = thirdPartyEmailNotification;
    }

    public void send(){
        thirdPartyEmailNotification.sendEmail();
    }
    
}
