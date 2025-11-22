package _26975.q9;

import java.util.Scanner;
import java.util.Date;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        TicketRecord record = null;

        while(record == null) {
            try {
                System.out.print("Airline Name: ");
                String airlineName = sc.nextLine();
                System.out.print("Address: ");
                String address = sc.nextLine();
                System.out.print("Contact Email: ");
                String email = sc.nextLine();

                System.out.print("Flight Number: ");
                String flightNumber = sc.nextLine();
                System.out.print("Destination: ");
                String destination = sc.nextLine();
                System.out.print("Departure Time: ");
                String departureTime = sc.nextLine();

                System.out.print("Passenger Name: ");
                String passengerName = sc.nextLine();
                System.out.print("Passport Number: ");
                String passport = sc.nextLine();
                System.out.print("Nationality: ");
                String nationality = sc.nextLine();

                System.out.print("Seat Number: ");
                String seatNumber = sc.nextLine();
                System.out.print("Seat Type (Economy/Business): ");
                String seatType = sc.nextLine();

                System.out.print("Ticket Number: ");
                String ticketNumber = sc.nextLine();
                System.out.print("Ticket Price: ");
                double price = Double.parseDouble(sc.nextLine());

                System.out.print("Baggage Weight: ");
                double weight = Double.parseDouble(sc.nextLine());
                System.out.print("Baggage Fee: ");
                double fee = Double.parseDouble(sc.nextLine());

                Date paymentDate = new Date();
                System.out.print("Payment Mode: ");
                String mode = sc.nextLine();

                record = new TicketRecord(
                        1, airlineName, address, email,
                        flightNumber, destination, departureTime,
                        passengerName, passport, nationality,
                        seatNumber, seatType,
                        ticketNumber, price,
                        weight, fee, paymentDate, mode
                );

            } catch(AirlineDataException e) {
                System.out.println("Error: " + e.getMessage() + ". Re-enter.");
            } catch(Exception e) {
                System.out.println("Invalid input. Try again.");
            }
        }

        System.out.println("\n--- Ticket Record ---");
        System.out.println("Airline: " + record.getAirlineName() + "26975");
        System.out.println("Flight: " + record.getFlightNumber()  + "26975"+ " to " + record.getDestination() + "26975");
        System.out.println("Passenger: " + record.getPassengerName() + "26975");
        System.out.println("Seat: " + record.getSeatNumber() + "26975" + " (" + record.getSeatType() + "26975" + ")");
        System.out.println("Ticket Price: " + record.getPrice() + "26975");
        System.out.println("Baggage Fee: " + record.getBaggageFee() + "26975");
        System.out.println("Total Fare: " + record.getTotalFare() + "26975");
        System.out.println("Payment Mode: " + record.getPaymentMode() + "26975");
        sc.close();
    }
}