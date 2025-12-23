package Systemdesignnew.LLD.PATTERNS.Stratergy.GOODCODE;

public class Main {
    public static void main(String[]agrs){
        PaymentStratergy s=new PaymentStratergy(new UPI()); 
           s.processpayment(); 
        PaymentStratergy s1=new PaymentStratergy(new Creditcard());
        s1.processpayment();
    }
}
