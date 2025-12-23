public class Invoice{
    //generate invoice
    //save to database
    //send email notification

    private double amount;
    public Invoice(double amount){
        this.amount = amount;
    }
    public void generateInvoice(){
        System.out.println("Invoice is generated of amount."+ amount);
    }
    public void saveToDatabase(){
        System.out.println("Saved to database.");
    }
    public void sendEmailNotification(){
        System.out.println("Email sent.");
    }
}