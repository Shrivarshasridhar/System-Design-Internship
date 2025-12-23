public class Main{
    public static void main(String[] args) {
        Invoice inv = new Invoice(5000.10);
        inv.generateInvoice();
        inv.saveToDatabase();
        inv.sendEmailNotification();
    }
}