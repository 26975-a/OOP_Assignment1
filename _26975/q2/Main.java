package _26975.q2;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        try {
            System.out.print("Enter School Name: " );
            String sName = sc.nextLine();
            System.out.print("Enter Address: ");
            String address = sc.nextLine();
            System.out.print("Enter Phone (10 digits): ");
            String phone = sc.nextLine();
            System.out.print("Enter Email: ");
            String email = sc.nextLine();

            System.out.print("Enter Student Name: ");
            String stuName = sc.nextLine();
            System.out.print("Enter Roll Number: ");
            int roll = sc.nextInt();
            sc.nextLine();
            System.out.print("Enter Grade: ");
            String grade = sc.nextLine();
            System.out.print("Enter Contact Number (10 digits): ");
            String contact = sc.nextLine();

            System.out.print("Enter Course Name: ");
            String course = sc.nextLine();
            System.out.print("Enter Course Code: ");
            String cCode = sc.nextLine();
            System.out.print("Enter Credit Hours: ");
            int credit = sc.nextInt();
            sc.nextLine();

            System.out.print("Enter Exam Name: ");
            String exam = sc.nextLine();
            System.out.print("Enter Max Marks: ");
            double maxMarks = sc.nextDouble();
            sc.nextLine();
            System.out.print("Enter Exam Date: ");
            String examDate = sc.nextLine();
            System.out.print("Enter Obtained Marks: ");
            double obtained = sc.nextDouble();
            sc.nextLine();
            System.out.print("Enter Remarks: ");
            String remarks = sc.nextLine();
            System.out.print("Enter Tuition Fee: ");
            double tuition = sc.nextDouble();
            System.out.print("Enter Exam Fee: ");
            double examFee = sc.nextDouble();

            StudentRecord record = new StudentRecord(
                    1, "2025-11-22", "2025-11-22",
                    sName, address, phone, email,
                    "Science", "DEP001",
                    "Mr. Smith", "Math", "smith@mail.com", "0123456789",
                    stuName, roll, grade, contact,
                    course, cCode, credit,
                    exam, maxMarks, examDate,
                    obtained, remarks,
                    tuition, examFee
            );

            record.calculateAverageMarks();

        } catch (SchoolDataException e) {
            System.out.println("Error: " + e.getMessage());
        }
    }
}