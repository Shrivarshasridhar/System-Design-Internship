public class Main{
    public static void main(String[] args) {
        Payment payment1 = new UPI();
        payment1.pay(5000);

        Payment payment2 = new Debitcard();
        payment2.pay(3000);
    }
}