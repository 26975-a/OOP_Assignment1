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
        System.out.println("Hospital: " + getHospitalName());
        System.out.println("Address: " + getAddress());
        System.out.println("Phone: " + getPhoneNumber());
        System.out.println("Email: " + getEmail());
        System.out.println("--- Patient Details ---");
        System.out.println("Name: " + getPatientName());
        System.out.println("Age: " + getAge());
        System.out.println("Gender: " + getGender());
        System.out.println("Contact: " + getContactNumber());
        System.out.println("--- Charges ---");
        System.out.println("Room Charges: " + getRoomCharges());
        System.out.println("Treatment Cost: " + getTreatmentCost());
        System.out.println("Doctor Fee: " + getDoctorFee());
        System.out.println("Medicine Cost: " + getMedicineCost());
        System.out.println("Total Bill: " + getTotalBill());
    }
}

