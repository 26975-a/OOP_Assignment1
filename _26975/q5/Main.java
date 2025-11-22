package _26975.q5;

import java.util.Date;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Company Name: "); String companyName = sc.nextLine();
        System.out.print("Address: "); String address = sc.nextLine();
        System.out.print("Phone (10 digits): "); String phone = sc.nextLine();

        System.out.print("Branch Name: "); String branchName = sc.nextLine();
        System.out.print("Location Code: "); String locationCode = sc.nextLine();

        System.out.print("Vehicle Type: "); String vehicleType = sc.nextLine();
        System.out.print("Registration Number: "); String registrationNumber = sc.nextLine();
        System.out.print("Daily Rate: "); double dailyRate = sc.nextDouble(); sc.nextLine();

        System.out.print("Customer Name: "); String customerName = sc.nextLine();
        System.out.print("License Number: "); String licenseNumber = sc.nextLine();
        System.out.print("Contact Number: "); String contactNumber = sc.nextLine();

        Date rentalDate = new Date();
        Date returnDate = new Date();

        System.out.print("Rental Days: "); int rentalDays = sc.nextInt(); sc.nextLine();
        System.out.print("Rental Charge: "); double rentalCharge = sc.nextDouble(); sc.nextLine();
        System.out.print("Penalty Charge: "); double penaltyCharge = sc.nextDouble(); sc.nextLine();
        System.out.print("Payment Mode: "); String paymentMode = sc.nextLine();
        System.out.print("Transaction ID: "); String transactionId = sc.nextLine();

        RentalRecord record = new RentalRecord(
            1, companyName, address, phone,
            branchName, locationCode,
            vehicleType, registrationNumber, dailyRate,
            customerName, licenseNumber, contactNumber,
            rentalDate, returnDate, rentalDays,
            rentalCharge, penaltyCharge,
            paymentMode, transactionId
        );

        System.out.println("\n--- Rental Details ---");
        System.out.println("Company: " + record.getCompanyName() + "26975");
        System.out.println("Branch: " + record.getBranchName() + "26975");
        System.out.println("Vehicle: " + record.getVehicleType() + "26975" + " (" + record.getRegistrationNumber()  + "26975"+ ")");
        System.out.println("Customer: " + record.getCustomerName() + "26975");
        System.out.println("Rental Days: " + record.getRentalDays() + "26975");
        System.out.println("Rental Charge: " + record.getRentalCharge() + "26975");
        System.out.println("Penalty Charge: " + record.getPenaltyCharge() + "26975");
        System.out.println("Total Charge: " + record.calculateTotalCharge() + "26975");
        System.out.println("Payment Mode: " + record.getPaymentMode() + "26975");
        System.out.println("Transaction ID: " + record.getTransactionId() + "26975");

        sc.close();
    }
}