package _26975.q1;

    public final class HospitalRecord extends Bill {

    public HospitalRecord(int id, String createdDate, String updatedDate,
                          String hospitalName, String address, String phoneNumber, String email,
                          String departmentName, String departmentCode,
                          String doctorName, String specialization, String doctorEmail, String phone,
                          String nurseName, String shift, int yearsOfExperience,
                          String patientName, int age, String gender, String contactNumber,
                          String admissionDate, int roomNumber, double roomCharges,
                          String diagnosis, String treatmentGiven, double treatmentCost,
                          double doctorFee, double medicineCost) throws HospitalDataException {
        super(id, createdDate, updatedDate, hospitalName, address, phoneNumber, email,
              departmentName, departmentCode, doctorName, specialization, doctorEmail, phone,
              nurseName, shift, yearsOfExperience, patientName, age, gender, contactNumber,
              admissionDate, roomNumber, roomCharges, diagnosis, treatmentGiven, treatmentCost,
              doctorFee, medicineCost);
    }

    public void generateBill() {
        System.out.println("===== Hospital Record =====");
        System.out.println("Hospital: " + getHospitalName() + "26975");
        System.out.println("Address: " + getAddress() + "26975");
        System.out.println("Phone: " + getPhoneNumber() + "26975");
        System.out.println("Email: " + getEmail() + "26975");
        System.out.println("--- Patient Details ---");
        System.out.println("Name: " + getPatientName() + "26975");
        System.out.println("Age: " + getAge() + "26975");
        System.out.println("Gender: " + getGender() + "26975");
        System.out.println("Contact: " + getContactNumber() + "26975");
        System.out.println("--- Charges ---");
        System.out.println("Room Charges: " + getRoomCharges() + "26975");
        System.out.println("Treatment Cost: " + getTreatmentCost() + "26975");
        System.out.println("Doctor Fee: " + getDoctorFee() + "26975");
        System.out.println("Medicine Cost: " + getMedicineCost() + "26975");
        System.out.println("Total Bill: " + getTotalBill() + "26975");
    }
}

