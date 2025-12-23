package Systemdesignnew.LLD.PATTERNS.Adapter;

public class Main {
    public static void main(String[] args) {
        EmailNotification inHouseEmail=new InHouseEmailNotification();
        ThirdPartyEmailNotification thirdPartyEmail=new ThirdPartyEmailNotification();
        Adapter ad=new Adapter(thirdPartyEmail);
        ad.send();

    }
}
