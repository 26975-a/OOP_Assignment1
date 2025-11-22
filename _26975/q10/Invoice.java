package _26975.q10;

public class Invoice extends Shipping {
    private double totalAmount;

    public Invoice(int id, String storeName, String addressStore, String email, String categoryName, String categoryCode,
                   String productName, String productCode, double price,
                   String customerName, String contactNumber, String customerAddress,
                   java.util.Date orderDate, String orderId,
                   String paymentMethod, String paymentStatus,
                   String shippingAddress, double shippingCost) throws ShoppingDataException {
        super(id, storeName, addressStore, email, categoryName, categoryCode, productName, productCode, price,
              customerName, contactNumber, customerAddress, orderDate, orderId, paymentMethod, paymentStatus, shippingAddress, shippingCost);
        this.totalAmount = getPrice() + getShippingCost();
    }

    public double getTotalAmount() { return totalAmount; }
}