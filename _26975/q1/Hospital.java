package _26975.q1;

    public class Hospital extends Entity {
    private String hospitalName;
    private String address;
    private String phoneNumber;
    private String email;

    public Hospital(int id, String createdDate, String updatedDate,
                    String hospitalName, String address, String phoneNumber, String email)
            throws HospitalDataException {
        super(id, createdDate, updatedDate);
        if (hospitalName == null || hospitalName.trim().isEmpty())
            throw new HospitalDataException("Hospital name required");
        if (address == null || address.trim().isEmpty())
            throw new HospitalDataException("Address required");
        if (phoneNumber == null || !phoneNumber.matches("\\d{10}"))
            throw new HospitalDataException("Phone must be exactly 10 digits");
        if (!isValidEmail(email))
            throw new HospitalDataException("Invalid email");

        this.hospitalName = hospitalName.trim();
        this.address = address.trim();
        this.phoneNumber = phoneNumber.trim();
        this.email = email.trim();
    }

    private boolean isValidEmail(String e) {
        return e != null && e.contains("@") && e.indexOf('@') < e.lastIndexOf('.') && e.length() >= 5;
    }

    public String getHospitalName() { return hospitalName; }
    public String getAddress() { return address; }
    public String getPhoneNumber() { return phoneNumber; }
    public String getEmail() { return email; }
}

