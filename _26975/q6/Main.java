package _26975.q6;

import java.util.Scanner;
import java.util.Date;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        AccountRecord account = null;

        while(account == null) {
            try {
                System.out.print("Bank Name: ");
                String bankName = sc.nextLine();
                System.out.print("Branch Code: ");
                String branchCode = sc.nextLine();
                System.out.print("Address: ");
                String address = sc.nextLine();

                System.out.print("Account Number: ");
                String accountNumber = sc.nextLine();
                System.out.print("Account Type: ");
                String accountType = sc.nextLine();
                System.out.print("Balance: ");
                double balance = Double.parseDouble(sc.nextLine());

                System.out.print("Customer Name: ");
                String customerName = sc.nextLine();
                System.out.print("Email: ");
                String email = sc.nextLine();
                System.out.print("Phone (10 digits): ");
                String phone = sc.nextLine();

                System.out.print("Transaction ID: ");
                String transId = sc.nextLine();
                System.out.print("Transaction Type: ");
                String transType = sc.nextLine();
                System.out.print("Transaction Amount: ");
                double amount = Double.parseDouble(sc.nextLine());

                System.out.print("Payment Amount: ");
                double paymentAmount = Double.parseDouble(sc.nextLine());

                Date paymentDate = new Date();

                account = new AccountRecord(
                        1, bankName, branchCode, address,
                        accountNumber, accountType, balance,
                        customerName, email, phone,
                        transId, transType, amount,
                        paymentAmount, paymentDate
                );

            } catch(BankDataException e) {
                System.out.println("Error: " + e.getMessage() + ". Please re-enter the values.");
            } catch(Exception e) {
                System.out.println("Invalid input. Please try again.");
            }
        }

        System.out.println("\n--- Account Record ---");
        System.out.println("Bank: " + account.getBankName() + "26975");
        System.out.println("Branch: " + account.getBranchCode() + "26975");
        System.out.println("Customer: " + account.getCustomerName() + "26975");
        System.out.println("Balance: " + account.getBalance() + "26975");
        System.out.println("Payment Amount: " + account.getPaymentAmount() + "26975");

        sc.close();
    }
}