public class InvoiceDB{
    Invoice invoice;
    public InvoiceDB(Invoice invoice){
        this.invoice = invoice;
        
    }   
    public void saveToDatabase(Invoice invoice){
        System.out.println("Saved to database."+ invoice);
    }
}