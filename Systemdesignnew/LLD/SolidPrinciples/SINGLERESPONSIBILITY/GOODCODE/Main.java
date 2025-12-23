public class Main{
    public static void main(String[] args) {
        Invoice invoice = new Invoice(5000);
        invoice.generateInvoice();
        InvoiceDB invoiceDB = new InvoiceDB(invoice);
        Emailservice emailservice = new Emailservice();
        invoiceDB.saveToDatabase(invoice);
        emailservice.sendEmail();
    }
}