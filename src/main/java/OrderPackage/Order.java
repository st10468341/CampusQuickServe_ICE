
package OrderPackage;

public class Order {

    //Constants
    public static final double VAT_RATE      = 0.15;
    public static final double DISCOUNT_RATE = 0.10;

    //Private attributes
    private String customerName;
    private String studentNumber;
    private String itemOrdered;
    private int    quantity;
    private double pricePerItem;

    //Constructor
    public Order(String customerName, String studentNumber, String itemOrdered, int quantity, double pricePerItem) {
        this.customerName  = customerName;
        this.studentNumber = studentNumber;
        this.itemOrdered   = itemOrdered;
        this.quantity      = quantity;
        this.pricePerItem  = pricePerItem;
    }

    //Getters
    public String getCustomerName()  { return customerName; }
    public String getStudentNumber() { return studentNumber; }
    public String getItemOrdered()   { return itemOrdered; }
    public int    getQuantity()      { return quantity; }
    public double getPricePerItem()  { return pricePerItem; }
    
    //Subtotal (before discount)
    public double calculateSubtotal() {
        return quantity * pricePerItem;
    }

    //Discount — 10% if quantity > 3, else R0.00
    public double calculateDiscount() {
        if (quantity > 3) {
            return calculateSubtotal() * DISCOUNT_RATE;
        }
        return 0.00;
    }

    //VAT applied AFTER discount
    public double calculateVAT() {
        return (calculateSubtotal() - calculateDiscount()) * VAT_RATE;
    }

    //Final total
    public double calculateTotal() {
        return (calculateSubtotal() - calculateDiscount()) + calculateVAT();
    }
    
    public String generateReceipt() {
        return "========== ORDER RECEIPT ==========\n"
             + "Customer Name  : " + customerName + "\n"
             + "Student Number : " + studentNumber + "\n"
             + "-----------------------------------\n"
             + "Item           : " + itemOrdered + "\n"
             + "Quantity       : " + quantity + "\n"
             + String.format("Price per Item : R%.2f%n", pricePerItem)
             + "-----------------------------------\n"
             + String.format("Subtotal       : R%.2f%n", calculateSubtotal())
             + String.format("Discount (10%%) : R%.2f%n", calculateDiscount())
             + String.format("VAT (15%%)      : R%.2f%n", calculateVAT())
             + String.format("TOTAL          : R%.2f%n", calculateTotal())
             + "===================================";
    }
}

    // ------------------------END OF FILE----------------------------------------------