package Systemdesignnew.LLD.PATTERNS.Stratergy.GOODCODE;

public class PaymentStratergy {
     private Stratergy st;
    public PaymentStratergy(Stratergy st) {
        this.st = st;
    }
    public void processpayment(){
        st.pay();
    }
}
