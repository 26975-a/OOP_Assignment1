package _26975.q10;

import java.util.Date;

public class Payment extends Order {
    private String paymentMethod;
    private String paymentStatus;

    public Payment(int id, String storeName, String addressStore, String email, String categoryName, String categoryCode,
                   String productName, String productCode, double price,
                   String customerName, String contactNumber, String customerAddress,
                   Date orderDate, String orderId,
                   String paymentMethod, String paymentStatus) throws ShoppingDataException {
        super(id, storeName, addressStore, email, categoryName, categoryCode, productName, productCode, price,
              customerName, contactNumber, customerAddress, orderDate, orderId);
        if(paymentMethod == null || paymentMethod.isEmpty()) throw new ShoppingDataException("Payment method required");
        if(paymentStatus == null || paymentStatus.isEmpty()) throw new ShoppingDataException("Payment status required");
        this.paymentMethod = paymentMethod;
        this.paymentStatus = paymentStatus;
    }

    public String getPaymentMethod() { return paymentMethod; }
    public String getPaymentStatus() { return paymentStatus; }
}