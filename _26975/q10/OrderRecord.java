package _26975.q10;

public final class OrderRecord extends Invoice {
    public OrderRecord(int id, String storeName, String addressStore, String email, String categoryName, String categoryCode,
                       String productName, String productCode, double price,
                       String customerName, String contactNumber, String customerAddress,
                       java.util.Date orderDate, String orderId,
                       String paymentMethod, String paymentStatus,
                       String shippingAddress, double shippingCost) throws ShoppingDataException {
        super(id, storeName, addressStore, email, categoryName, categoryCode, productName, productCode, price,
              customerName, contactNumber, customerAddress, orderDate, orderId, paymentMethod, paymentStatus, shippingAddress, shippingCost);
    }
}