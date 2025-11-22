package _26975.q4;

import java.util.Date;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Hotel Name: "); String hotelName = sc.nextLine();
        System.out.print("Address: "); String address = sc.nextLine();
        System.out.print("Phone (10 digits): "); String phone = sc.nextLine();
        System.out.print("Email: "); String email = sc.nextLine();

        System.out.print("Room Number: "); int roomNumber = sc.nextInt(); sc.nextLine();
        System.out.print("Room Type: "); String roomType = sc.nextLine();
        System.out.print("Price per Night: "); double pricePerNight = sc.nextDouble(); sc.nextLine();

        System.out.print("Customer Name: "); String customerName = sc.nextLine();
        System.out.print("Customer Email: "); String customerEmail = sc.nextLine();
        System.out.print("Contact Number: "); String contactNumber = sc.nextLine();

        Date today = new Date();

        System.out.print("Service Name: "); String serviceName = sc.nextLine();
        System.out.print("Service Cost: "); double serviceCost = sc.nextDouble(); sc.nextLine();

        System.out.print("Payment Method: "); String paymentMethod = sc.nextLine();

        System.out.print("Rating (1-5): "); int rating = sc.nextInt(); sc.nextLine();
        System.out.print("Comments: "); String comments = sc.nextLine();

        ReservationRecord record = new ReservationRecord(
            1, hotelName, address, phone, email,
            roomNumber, roomType, pricePerNight,
            customerName, customerEmail, contactNumber,
            today, today, today,
            serviceName, serviceCost,
            paymentMethod, today,
            rating, comments
        );

        System.out.println("\n--- Reservation Details ---");
        System.out.println("Hotel: " + record.getHotelName() + "26975");
        System.out.println("Address: " + record.getAddress() + "26975");
        System.out.println("Phone: " + record.getPhoneNumber());
        System.out.println("Email: " + record.getEmail() + "26975");
        System.out.println("Room Number: " + record.getRoomNumber() + "26975");
        System.out.println("Room Type: " + record.getRoomType() + "26975");
        System.out.println("Customer Name: " + record.getCustomerName() + "26975");
        System.out.println("Customer Email: " + record.getCustomerEmail() + "26975");
        System.out.println("Contact: " + record.getContactNumber() + "26975");
        System.out.println("Service: " + record.getServiceName() + "26975");
        System.out.println("Payment Method: " + record.getPaymentMethod() + "26975");
        System.out.println("Rating: " + record.getRating() + "26975");
        System.out.println("Total Bill: " + record.generateBill() + "26975");

        sc.close();
    }
}