package _26975.q7;

import java.util.Scanner;
import java.util.Date;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        RealEstateRecord record = null;

        while(record == null) {
            try {
                System.out.print("Agency Name: ");
                String agencyName = sc.nextLine();
                System.out.print("Location: ");
                String location = sc.nextLine();
                System.out.print("Phone (10 digits): ");
                String agencyPhone = sc.nextLine();

                System.out.print("Agent Name: ");
                String agentName = sc.nextLine();
                System.out.print("Agent Email: ");
                String agentEmail = sc.nextLine();
                System.out.print("License Number: ");
                String license = sc.nextLine();

                System.out.print("Property Code: ");
                String propertyCode = sc.nextLine();
                System.out.print("Property Type: ");
                String propertyType = sc.nextLine();
                System.out.print("Property Price: ");
                double price = Double.parseDouble(sc.nextLine());

                System.out.print("Buyer Name: ");
                String buyerName = sc.nextLine();
                System.out.print("Buyer Email: ");
                String buyerEmail = sc.nextLine();

                Date agreementDate = new Date();
                System.out.print("Agreement Terms: ");
                String terms = sc.nextLine();

                System.out.print("Payment Amount: ");
                double paymentAmount = Double.parseDouble(sc.nextLine());
                Date paymentDate = new Date();

                System.out.print("Commission Rate (%): ");
                double rate = Double.parseDouble(sc.nextLine());

                record = new RealEstateRecord(
                        1, agencyName, location, agencyPhone,
                        agentName, agentEmail, license,
                        propertyCode, propertyType, price,
                        buyerName, buyerEmail,
                        agreementDate, terms,
                        paymentAmount, paymentDate,
                        rate
                );

            } catch(RealEstateDataException e) {
                System.out.println("Error: " + e.getMessage() + ". Please re-enter.");
            } catch(Exception e) {
                System.out.println("Invalid input. Please try again.");
            }
        }

        System.out.println("\n--- Real Estate Record ---");
        System.out.println("Agency: " + record.getAgencyName() + "26975");
        System.out.println("Agent: " + record.getAgentName() + "26975");
        System.out.println("Property: " + record.getPropertyCode() + "26975" + " (" + record.getPropertyType() + ")");
        System.out.println("Buyer: " + record.getBuyerName() + "26975");
        System.out.println("Price: " + record.getPrice() + "26975");
        System.out.println("Payment: " + record.getPaymentAmount() + "26975");
        System.out.println("Commission: " + record.getCommissionAmount() + "26975");
        sc.close();
    }
}