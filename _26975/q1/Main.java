package _26975.q1;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        try {
            System.out.print("Enter Hospital Name: ");
            String hName = sc.nextLine();
            System.out.print("Enter Address: ");
            String address = sc.nextLine();
            System.out.print("Enter Phone Number (10 digits): ");
            String phone = sc.nextLine();
            System.out.print("Enter Email: ");
            String email = sc.nextLine();

            System.out.print("Enter Patient Name: ");
            String pName = sc.nextLine();
            System.out.print("Enter Age: ");
            int age = sc.nextInt();
            sc.nextLine(); // consume newline
            System.out.print("Enter Gender (Male/Female/Other): ");
            String gender = sc.nextLine();
            System.out.print("Enter Contact Number (10 digits): ");
            String contact = sc.nextLine();

            System.out.print("Enter Admission Date: ");
            String admissionDate = sc.nextLine();
            System.out.print("Enter Room Number: ");
            int roomNumber = sc.nextInt();
            System.out.print("Enter Room Charges: ");
            double roomCharges = sc.nextDouble();
            sc.nextLine();

            System.out.print("Enter Diagnosis: ");
            String diagnosis = sc.nextLine();
            System.out.print("Enter Treatment Given: ");
            String treatment = sc.nextLine();
            System.out.print("Enter Treatment Cost: ");
            double treatmentCost = sc.nextDouble();

            System.out.print("Enter Doctor Fee: ");
            double doctorFee = sc.nextDouble();
            System.out.print("Enter Medicine Cost: ");
            double medicineCost = sc.nextDouble();

            HospitalRecord record = new HospitalRecord(
                    1, "2025-11-22", "2025-11-22",
                    hName, address, phone, email,
                    "General", "DEP001",
                    "Dr. Smith", "General", "dr.smith@mail.com", "0123456789",
                    "Nurse Joy", "Day", 5,
                    pName, age, gender, contact,
                    admissionDate, roomNumber, roomCharges,
                    diagnosis, treatment, treatmentCost,
                    doctorFee, medicineCost
            );

            record.generateBill();

        } catch (HospitalDataException e) {
            System.out.println("Error: " + e.getMessage());
        }
    }
}