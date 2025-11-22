package _26975.q10;

import java.util.Scanner;
import java.util.Date;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        OrderRecord record = null;

        while(record == null) {
            try {
                System.out.print("Store Name: ");
                String storeName = sc.nextLine();
                System.out.print("Store Address: ");
                String address = sc.nextLine();
                System.out.print("Store Email: ");
                String email = sc.nextLine();

                System.out.print("Category Name: ");
                String categoryName = sc.nextLine();
                System.out.print("Category Code: ");
                String categoryCode = sc.nextLine();

                System.out.print("Product Name: ");
                String productName = sc.nextLine();
                System.out.print("Product Code: ");
                String productCode = sc.nextLine();
                System.out.print("Price: ");
                double price = Double.parseDouble(sc.nextLine());

                System.out.print("Customer Name: ");
                String customerName = sc.nextLine();
                System.out.print("Customer Contact: ");
                String contact = sc.nextLine();
                System.out.print("Customer Address: ");
                String customerAddress = sc.nextLine();

                Date orderDate = new Date();
                System.out.print("Order ID: ");
                String orderId = sc.nextLine();

                System.out.print("Payment Method: ");
                String paymentMethod = sc.nextLine();
                System.out.print("Payment Status: ");
                String paymentStatus = sc.nextLine();

                System.out.print("Shipping Address: ");
                String shippingAddress = sc.nextLine();
                System.out.print("Shipping Cost: ");
                double shippingCost = Double.parseDouble(sc.nextLine());

                record = new OrderRecord(
                        1, storeName, address, email,
                        categoryName, categoryCode,
                        productName, productCode, price,
                        customerName, contact, customerAddress,
                        orderDate, orderId,
                        paymentMethod, paymentStatus,
                        shippingAddress, shippingCost
                );

            } catch(ShoppingDataException e) {
                System.out.println("Error: " + e.getMessage() + ". Re-enter.");
            } catch(Exception e) {
                System.out.println("Invalid input. Try again.");
            }
        }

        System.out.println("\n--- Order Record ---");
        System.out.println("Store: " + record.getStoreName() + "26975");
        System.out.println("Category: " + record.getCategoryName() + "26975");
        System.out.println("Product: " + record.getProductName() + "26975" + " - " + record.getPrice() + "26975");
        System.out.println("Customer: " + record.getCustomerName() + "26975");
        System.out.println("Shipping Address: " + record.getShippingAddress() + "26975");
        System.out.println("Total Amount: " + record.getTotalAmount() + "26975");
        System.out.println("Payment Status: " + record.getPaymentStatus() + "26975");
        sc.close();
    }
}