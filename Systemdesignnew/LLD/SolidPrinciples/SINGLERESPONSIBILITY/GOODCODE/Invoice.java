public class Invoice{
    private double amount;
    public Invoice(double amount){
        this.amount = amount;
    }

    public void generateInvoice(){
        System.out.println("Invoice is generated of amount."+ amount);
    }
    public double getAmount(){
        return amount;
    }
    
}