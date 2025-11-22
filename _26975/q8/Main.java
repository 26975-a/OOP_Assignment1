package _26975.q8;

import java.util.Scanner;
import java.util.Date;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        LibraryRecord record = null;

        while(record == null) {
            try {
                System.out.print("Library Name: ");
                String libraryName = sc.nextLine();
                System.out.print("Location: ");
                String location = sc.nextLine();
                System.out.print("Phone (10 digits): ");
                String phone = sc.nextLine();

                System.out.print("Section Name: ");
                String sectionName = sc.nextLine();
                System.out.print("Section Code: ");
                String sectionCode = sc.nextLine();

                System.out.print("Book Title: ");
                String title = sc.nextLine();
                System.out.print("Author: ");
                String author = sc.nextLine();
                System.out.print("ISBN: ");
                String isbn = sc.nextLine();

                System.out.print("Member Name: ");
                String memberName = sc.nextLine();
                System.out.print("Member ID: ");
                int memberId = Integer.parseInt(sc.nextLine());
                System.out.print("Contact Number: ");
                String contact = sc.nextLine();

                Date borrowDate = new Date();
                Date returnDate = new Date();

                System.out.print("Fine Amount: ");
                double fineAmount = Double.parseDouble(sc.nextLine());
                System.out.print("Days Late: ");
                int daysLate = Integer.parseInt(sc.nextLine());

                Date paymentDate = new Date();
                System.out.print("Payment Mode: ");
                String mode = sc.nextLine();

                record = new LibraryRecord(
                        1, libraryName, location, phone,
                        sectionName, sectionCode,
                        title, author, isbn,
                        memberName, memberId, contact,
                        borrowDate, returnDate,
                        fineAmount, daysLate,
                        paymentDate, mode
                );

            } catch(LibraryDataException e) {
                System.out.println("Error: " + e.getMessage() + ". Re-enter.");
            } catch(Exception e) {
                System.out.println("Invalid input. Try again.");
            }
        }

        System.out.println("\n--- Library Record ---");
        System.out.println("Library: " + record.getLibraryName() + "26975");
        System.out.println("Section: " + record.getSectionName());
        System.out.println("Book: " + record.getTitle() + "26975");
        System.out.println("Member: " + record.getMemberName() + "26975");
        System.out.println("Fine: " + record.getTotalFine() + "26975");
        System.out.println("Payment Mode: " + record.getPaymentMode());
        sc.close();
    }
}