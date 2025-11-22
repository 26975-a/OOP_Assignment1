package _26975.q1;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String sid = "26975";

        int entityId;
        while (true) {
            System.out.print("Enter Entity ID: ");
            String line = sc.nextLine().trim();
            try {
                entityId = Integer.parseInt(line);
                if (entityId <= 0) throw new NumberFormatException();
                break;
            } catch (Exception e) {
                System.out.println("Invalid ID. Try again.");
            }
        }

        String createdDate;
        while (true) {
            System.out.print("Enter Created Date (non-empty): ");
            createdDate = sc.nextLine().trim();
            if (!createdDate.isEmpty()) break;
            System.out.println("Date required. Try again.");
        }

        String updatedDate;
        while (true) {
            System.out.print("Enter Updated Date (non-empty): ");
            updatedDate = sc.nextLine().trim();
            if (!updatedDate.isEmpty()) break;
            System.out.println("Date required. Try again.");
        }

        String hospitalName;
        while (true) {
            System.out.print("Enter Hospital Name: ");
            hospitalName = sc.nextLine().trim();
            if (!hospitalName.isEmpty()) break;
            System.out.println("Hospital name required.");
        }

        String address;
        while (true) {
            System.out.print("Enter Hospital Address: ");
            address = sc.nextLine().trim();
            if (!address.isEmpty()) break;
            System.out.println("Address required.");
        }

        String phoneNumber;
        while (true) {
            System.out.print("Enter Hospital Phone (10 digits): ");
            phoneNumber = sc.nextLine().trim();
            if (phoneNumber.matches("\\d{10}")) break;
            System.out.println("Phone must be 10 digits.");
        }

        String email;
        while (true) {
            System.out.print("Enter Hospital Email: ");
            email = sc.nextLine().trim();
            if (email.matches("^[\\w.-]+@[\\w.-]+\\.\\w+$")) break;
            System.out.println("Invalid email format.");
        }

        String departmentName;
        while (true) {
            System.out.print("Enter Department Name: ");
            departmentName = sc.nextLine().trim();
            if (!departmentName.isEmpty()) break;
            System.out.println("Department name required.");
        }

        String departmentCode;
        while (true) {
            System.out.print("Enter Department Code (alphanumeric, >=3 chars): ");
            departmentCode = sc.nextLine().trim();
            if (departmentCode.matches("[A-Za-z0-9]{3,}")) break;
            System.out.println("Invalid department code.");
        }

        String doctorName;
        while (true) {
            System.out.print("Enter Doctor Name: ");
            doctorName = sc.nextLine().trim();
            if (!doctorName.isEmpty()) break;
            System.out.println("Doctor name required.");
        }

        String specialization;
        while (true) {
            System.out.print("Enter Doctor Specialization: ");
            specialization = sc.nextLine().trim();
            if (!specialization.isEmpty()) break;
            System.out.println("Specialization required.");
        }

        String doctorEmail;
        while (true) {
            System.out.print("Enter Doctor Email: ");
            doctorEmail = sc.nextLine().trim();
            if (doctorEmail.matches("^[\\w.-]+@[\\w.-]+\\.\\w+$")) break;
            System.out.println("Invalid email format.");
        }

        String doctorPhone;
        while (true) {
            System.out.print("Enter Doctor Phone (10 digits): ");
            doctorPhone = sc.nextLine().trim();
            if (doctorPhone.matches("\\d{10}")) break;
            System.out.println("Phone must be 10 digits.");
        }

        String nurseName;
        while (true) {
            System.out.print("Enter Nurse Name: ");
            nurseName = sc.nextLine().trim();
            if (!nurseName.isEmpty()) break;
            System.out.println("Nurse name required.");
        }

        String shift;
        while (true) {
            System.out.print("Enter Nurse Shift (Day/Night): ");
            shift = sc.nextLine().trim();
            if (shift.equalsIgnoreCase("Day") || shift.equalsIgnoreCase("Night")) {
                shift = Character.toUpperCase(shift.charAt(0)) + shift.substring(1).toLowerCase();
                break;
            }
            System.out.println("Shift must be 'Day' or 'Night'.");
        }

        int yearsOfExperience;
        while (true) {
            System.out.print("Enter Nurse Years of Experience (>=0): ");
            String line = sc.nextLine().trim();
            try {
                yearsOfExperience = Integer.parseInt(line);
                if (yearsOfExperience < 0) throw new NumberFormatException();
                break;
            } catch (Exception e) {
                System.out.println("Invalid number. Try again.");
            }
        }

        String patientName;
        while (true) {
            System.out.print("Enter Patient Name: ");
            patientName = sc.nextLine().trim();
            if (!patientName.isEmpty()) break;
            System.out.println("Patient name required.");
        }

        int age;
        while (true) {
            System.out.print("Enter Patient Age (>0): ");
            String line = sc.nextLine().trim();
            try {
                age = Integer.parseInt(line);
                if (age <= 0) throw new NumberFormatException();
                break;
            } catch (Exception e) {
                System.out.println("Invalid age. Try again.");
            }
        }

        String gender;
        while (true) {
            System.out.print("Enter Patient Gender (Male/Female/Other): ");
            gender = sc.nextLine().trim();
            if (gender.equalsIgnoreCase("Male") || gender.equalsIgnoreCase("Female") || gender.equalsIgnoreCase("Other")) {
                gender = Character.toUpperCase(gender.charAt(0)) + gender.substring(1).toLowerCase();
                break;
            }
            System.out.println("Gender must be Male, Female or Other.");
        }

        String contactNumber;
        while (true) {
            System.out.print("Enter Patient Contact Number (10 digits): ");
            contactNumber = sc.nextLine().trim();
            if (contactNumber.matches("\\d{10}")) break;
            System.out.println("Contact must be 10 digits.");
        }

        String admissionDate;
        while (true) {
            System.out.print("Enter Admission Date (non-empty): ");
            admissionDate = sc.nextLine().trim();
            if (!admissionDate.isEmpty()) break;
            System.out.println("Admission date required.");
        }

        int roomNumber;
        while (true) {
            System.out.print("Enter Room Number (>0): ");
            String line = sc.nextLine().trim();
            try {
                roomNumber = Integer.parseInt(line);
                if (roomNumber <= 0) throw new NumberFormatException();
                break;
            } catch (Exception e) {
                System.out.println("Invalid room number. Try again.");
            }
        }

        double roomCharges;
        while (true) {
            System.out.print("Enter Room Charges (>0): ");
            String line = sc.nextLine().trim();
            try {
                roomCharges = Double.parseDouble(line);
                if (roomCharges <= 0) throw new NumberFormatException();
                break;
            } catch (Exception e) {
                System.out.println("Invalid amount. Try again.");
            }
        }

        String diagnosis;
        while (true) {
            System.out.print("Enter Diagnosis: ");
            diagnosis = sc.nextLine().trim();
            if (!diagnosis.isEmpty()) break;
            System.out.println("Diagnosis required.");
        }

        String treatmentGiven;
        while (true) {
            System.out.print("Enter Treatment Given: ");
            treatmentGiven = sc.nextLine().trim();
            if (!treatmentGiven.isEmpty()) break;
            System.out.println("Treatment required.");
        }

        double treatmentCost;
        while (true) {
            System.out.print("Enter Treatment Cost (>0): ");
            String line = sc.nextLine().trim();
            try {
                treatmentCost = Double.parseDouble(line);
                if (treatmentCost <= 0) throw new NumberFormatException();
                break;
            } catch (Exception e) {
                System.out.println("Invalid amount. Try again.");
            }
        }

        double doctorFee;
        while (true) {
            System.out.print("Enter Doctor Fee (>0): ");
            String line = sc.nextLine().trim();
            try {
                doctorFee = Double.parseDouble(line);
                if (doctorFee < 0) throw new NumberFormatException();
                break;
            } catch (Exception e) {
                System.out.println("Invalid amount. Try again.");
            }
        }

        double medicineCost;
        while (true) {
            System.out.print("Enter Medicine Cost (>0): ");
            String line = sc.nextLine().trim();
            try {
                medicineCost = Double.parseDouble(line);
                if (medicineCost < 0) throw new NumberFormatException();
                break;
            } catch (Exception e) {
                System.out.println("Invalid amount. Try again.");
            }
        }

        try {
            Hospital hospital = new Hospital(entityId, createdDate, updatedDate, hospitalName, address, phoneNumber, email);
            Department department = new Department(entityId, createdDate, updatedDate, hospitalName, address, phoneNumber, email, departmentName, departmentCode);
            Doctor doctor = new Doctor(entityId, createdDate, updatedDate, hospitalName, address, phoneNumber, email, departmentName, departmentCode, doctorName, specialization, doctorEmail, doctorPhone);
            Nurse nurse = new Nurse(entityId, createdDate, updatedDate, hospitalName, address, phoneNumber, email, departmentName, departmentCode, doctorName, specialization, doctorEmail, doctorPhone, nurseName, shift, yearsOfExperience);
            Patient patient = new Patient(entityId, createdDate, updatedDate, hospitalName, address, phoneNumber, email, departmentName, departmentCode, doctorName, specialization, doctorEmail, doctorPhone, nurseName, shift, yearsOfExperience, patientName, age, gender, contactNumber);
            Admission admission = new Admission(entityId, createdDate, updatedDate, hospitalName, address, phoneNumber, email, departmentName, departmentCode, doctorName, specialization, doctorEmail, doctorPhone, nurseName, shift, yearsOfExperience, patientName, age, gender, contactNumber, admissionDate, roomNumber, roomCharges);
            Treatment treatment = new Treatment(entityId, createdDate, updatedDate, hospitalName, address, phoneNumber, email, departmentName, departmentCode, doctorName, specialization, doctorEmail, doctorPhone, nurseName, shift, yearsOfExperience, patientName, age, gender, contactNumber, admissionDate, roomNumber, roomCharges, diagnosis, treatmentGiven, treatmentCost);
            Bill bill = new Bill(entityId, createdDate, updatedDate, hospitalName, address, phoneNumber, email, departmentName, departmentCode, doctorName, specialization, doctorEmail, doctorPhone, nurseName, shift, yearsOfExperience, patientName, age, gender, contactNumber, admissionDate, roomNumber, roomCharges, diagnosis, treatmentGiven, treatmentCost, doctorFee, medicineCost);
            HospitalRecord record = new HospitalRecord(entityId, createdDate, updatedDate, hospitalName, address, phoneNumber, email, departmentName, departmentCode, doctorName, specialization, doctorEmail, doctorPhone, nurseName, shift, yearsOfExperience, patientName, age, gender, contactNumber, admissionDate, roomNumber, roomCharges, diagnosis, treatmentGiven, treatmentCost, doctorFee, medicineCost);

            System.out.println("Patient Name: " + patient.getPatientName() + " " + sid);
            System.out.println("Patient Age: " + patient.getAge() + " " + sid);
            System.out.println("Patient Gender: " + patient.getGender() + " " + sid);
            System.out.println("Patient Contact: " + patient.getContactNumber() + " " + sid);
            System.out.println("Hospital: " + hospital.getHospitalName() + " " + sid);
            System.out.println("Hospital Address: " + hospital.getAddress() + " " + sid);
            System.out.println("Hospital Phone: " + hospital.getPhoneNumber() + " " + sid);
            System.out.println("Hospital Email: " + hospital.getEmail() + " " + sid);
            System.out.println("Department: " + department.getDepartmentName() + " " + sid);
            System.out.println("Department Code: " + department.getDepartmentCode() + " " + sid);
            System.out.println("Doctor: " + doctor.getDoctorName() + " (" + doctor.getSpecialization() + ") " + sid);
            System.out.println("Nurse: " + nurse.getNurseName() + " (" + nurse.getShift() + ") " + sid);
            System.out.println("Admission Date: " + admission.getAdmissionDate() + " " + sid);
            System.out.println("Room Number: " + admission.getRoomNumber() + " " + sid);
            System.out.println("Room Charges: " + admission.getRoomCharges() + " " + sid);
            System.out.println("Diagnosis: " + treatment.getDiagnosis() + " " + sid);
            System.out.println("Treatment Given: " + treatment.getTreatmentGiven() + " " + sid);
            System.out.println("Treatment Cost: " + treatment.getTreatmentCost() + " " + sid);
            System.out.println("Doctor Fee: " + bill.getDoctorFee() + " " + sid);
            System.out.println("Medicine Cost: " + bill.getMedicineCost() + " " + sid);
            System.out.println("Total Bill: " + bill.getTotalBill() + " " + sid);

        } catch (Exception e) {
            System.out.println("Error: " + e.getMessage() + " " + sid);
        }

        sc.close();
    }
}