package invoice;


public class InvoceTest {

    public static void main(String[] args) {
        Invoice invoice = new Invoice("A123", "USB Flash Drive", 5, 12.50);
        Invoice invalidInvoice = new Invoice("B456", "Invalid Item", -3, -20);
       
        System.out.println("Part Number: " + invoice.getPartNumber());
        System.out.println("Part Description: " + invoice.getPartDescription());
        System.out.println("Quantity: " + invoice.getQuantity());
        System.out.println("Price per item: " + invoice.getPrice());
        System.out.println("Invoice Amount: " + invoice.getInvoiceAmount());

        System.out.println("Testing invalid values:");
        System.out.println("Quantity: " + invalidInvoice.getQuantity());     
        System.out.println("Price per item: " + invalidInvoice.getPrice()); 
        System.out.println("Invoice Amount: " + invalidInvoice.getInvoiceAmount());

    }
}
