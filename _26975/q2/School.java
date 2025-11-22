package _26975.q2;

public class School extends Entity {
    private String schoolName;
    private String address;
    private String phoneNumber;
    private String email;

    public School(int id, String createdDate, String updatedDate,
                  String schoolName, String address, String phoneNumber, String email)
            throws SchoolDataException {
        super(id, createdDate, updatedDate);
        if (schoolName == null || schoolName.trim().isEmpty())
            throw new SchoolDataException("School name required");
        if (address == null || address.trim().isEmpty())
            throw new SchoolDataException("Address required");
        if (phoneNumber == null || !phoneNumber.matches("\\d{10}"))
            throw new SchoolDataException("Phone must be exactly 10 digits");
        if (!isValidEmail(email))
            throw new SchoolDataException("Invalid email");

        this.schoolName = schoolName.trim();
        this.address = address.trim();
        this.phoneNumber = phoneNumber.trim();
        this.email = email.trim();
    }

    private boolean isValidEmail(String e) {
        return e != null && e.contains("@") && e.indexOf('@') < e.lastIndexOf('.') && e.length() >= 5;
    }

    public String getSchoolName() { return schoolName; }
    public String getAddress() { return address; }
    public String getPhoneNumber() { return phoneNumber; }
    public String getEmail() { return email; }
}
