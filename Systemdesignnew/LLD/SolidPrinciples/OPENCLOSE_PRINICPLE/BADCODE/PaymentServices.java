public class PaymentServices{
    public void pay(String paymentType, double amount){
        if(paymentType.equals("UPI")){
            System.out.println("Paid using UPI"+ amount);
        }
        else if(paymentType.equals("DEBITCARD")){
            System.out.println("Paid using debit card."+ amount);
        }
        else{
            throw new IllegalArgumentException("Invalid payment type");
        }
    }
}