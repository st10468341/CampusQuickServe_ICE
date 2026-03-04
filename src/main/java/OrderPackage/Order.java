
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
}