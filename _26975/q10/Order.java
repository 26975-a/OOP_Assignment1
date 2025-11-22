package _26975.q10;

import java.util.Date;

public class Order extends Customer {
    private Date orderDate;
    private String orderId;

    public Order(int id, String storeName, String addressStore, String email, String categoryName, String categoryCode,
                 String productName, String productCode, double price,
                 String customerName, String contactNumber, String customerAddress,
                 Date orderDate, String orderId) throws ShoppingDataException {
        super(id, storeName, addressStore, email, categoryName, categoryCode, productName, productCode, price, customerName, contactNumber, customerAddress);
        if(orderDate == null) throw new ShoppingDataException("Order date required");
        if(orderId == null || orderId.isEmpty()) throw new ShoppingDataException("Order ID required");
        this.orderDate = orderDate;
        this.orderId = orderId;
    }

    public Date getOrderDate() { return orderDate; }
    public String getOrderId() { return orderId; }
}