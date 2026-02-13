package invoice;

public class Invoice {
    private String partNumber;
    private String partDescription;
    private int quantity;
    private double price;

    public Invoice(String partNumber, String partDescribtion, int quantity, double price){
        this.partDescription=partDescribtion;
        this.partNumber=partNumber;

        if(quantity>0){
            this.quantity=quantity;
        } else{
            this.quantity=0;
        }
        if(price>0){
            this.price=price;
        } else {
            this.price=0.0;
        }
    }

    public void setPartDescription(String partDescription) {
        this.partDescription = partDescription;
    }
    public String getPartDescription() {
        return partDescription;
    }
    public void setPartNumber(String partNumber) {
        this.partNumber = partNumber;
    }
    public String getPartNumber() {
        return partNumber;
    }
    public void setPrice(double price) {
        this.price = price;
    }
    public double getPrice() {
        return price;
    }
    public void setQuantity(int quantity) {
        this.quantity = quantity;
    }
    public int getQuantity() {
        return quantity;
    }

    public double getInvoiceAmount() {
        return quantity*price;
    }
}
