package _26975.q3;


public class Manager extends Department {
    private String managerName;
    private String managerEmail;
    private String phone;

    public Manager(int id, String createdDate, String updatedDate,
                   String companyName, String address, String phoneNumber, String email,
                   String departmentName, String departmentCode,
                   String managerName, String managerEmail, String phone) throws PayrollDataException {
        super(id, createdDate, updatedDate, companyName, address, phoneNumber, email, departmentName, departmentCode);

        if (managerName == null || managerName.trim().isEmpty())
            throw new PayrollDataException("Manager name required");
        if (!isValidEmail(managerEmail))
            throw new PayrollDataException("Invalid manager email");
        if (phone == null || !phone.matches("\\d{10}"))
            throw new PayrollDataException("Phone must be 10 digits");

        this.managerName = managerName.trim();
        this.managerEmail = managerEmail.trim();
        this.phone = phone.trim();
    }

    private boolean isValidEmail(String e) {
        return e != null && e.contains("@") && e.indexOf('@') < e.lastIndexOf('.') && e.length() >= 5;
    }

    public String getManagerName() { return managerName; }
    public String getManagerEmail() { return managerEmail; }
    public String getPhone() { return phone; }
}
