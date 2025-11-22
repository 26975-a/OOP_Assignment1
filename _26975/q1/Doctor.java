package _26975.q1;

public class Doctor extends Department {
      private String doctorName;
    private String specialization;
    private String doctorEmail;
    private String phone;

    public Doctor(int id, String createdDate, String updatedDate,
                  String hospitalName, String address, String phoneNumber, String email,
                  String departmentName, String departmentCode,
                  String doctorName, String specialization, String doctorEmail, String phone)
            throws HospitalDataException {
        super(id, createdDate, updatedDate, hospitalName, address, phoneNumber, email,
              departmentName, departmentCode);

        if (doctorName == null || doctorName.trim().isEmpty())
            throw new HospitalDataException("Doctor name required");
        if (specialization == null || specialization.trim().isEmpty())
            throw new HospitalDataException("Specialization required");
        if (!isValidEmail(doctorEmail))
            throw new HospitalDataException("Invalid doctor email");
        if (phone == null || !phone.matches("\\d{10}"))
            throw new HospitalDataException("Doctor phone must be 10 digits");

        this.doctorName = doctorName.trim();
        this.specialization = specialization.trim();
        this.doctorEmail = doctorEmail.trim();
        this.phone = phone.trim();
    }

    private boolean isValidEmail(String e) {
        return e != null && e.contains("@") && e.indexOf('@') < e.lastIndexOf('.') && e.length() >= 5;
    }

    public String getDoctorName() { return doctorName; }
    public String getSpecialization() { return specialization; }
    public String getDoctorEmail() { return doctorEmail; }
    public String getPhone() { return phone; }
}

