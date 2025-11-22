package _26975.q3;


import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        try {
            System.out.print("Enter Company Name: ");
            String comp = sc.nextLine();
            System.out.print("Enter Address: ");
            String addr = sc.nextLine();
            System.out.print("Enter Phone (10 digits): ");
            String phone = sc.nextLine();
            System.out.print("Enter Email: ");
            String email = sc.nextLine();

            System.out.print("Enter Employee Name: ");
            String eName = sc.nextLine();
            System.out.print("Enter Employee ID: ");
            int eId = sc.nextInt();
            sc.nextLine();
            System.out.print("Enter Designation: ");
            String desig = sc.nextLine();
            System.out.print("Enter Contact Number (10 digits): ");
            String contact = sc.nextLine();

            System.out.print("Enter Total Days: ");
            int totalDays = sc.nextInt();
            System.out.print("Enter Present Days: ");
            int present = sc.nextInt();
            System.out.print("Enter Leave Days: ");
            int leave = sc.nextInt();

            System.out.print("Enter Housing Allowance: ");
            double housing = sc.nextDouble();
            System.out.print("Enter Transport Allowance: ");
            double transport = sc.nextDouble();

            System.out.print("Enter Tax Deduction: ");
            double tax = sc.nextDouble();
            System.out.print("Enter Loan Deduction: ");
            double loan = sc.nextDouble();

            System.out.print("Enter Basic Salary: ");
            double basic = sc.nextDouble();

            PayrollRecord payroll = new PayrollRecord(
                    1, "2025-11-22", "2025-11-22",
                    comp, addr, phone, email,
                    "Finance", "DEP001",
                    "Mr. Boss", "boss@mail.com", "0123456789",
                    eName, eId, desig, contact,
                    totalDays, present, leave,
                    housing, transport,
                    tax, loan,
                    basic
            );

            payroll.calculateNetSalary();

        } catch (PayrollDataException e) {
            System.out.println("Error: " + e.getMessage());
        }
        sc.close();
    }
}
