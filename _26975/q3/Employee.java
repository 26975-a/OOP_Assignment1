package _26975.q3;


public class Employee extends Manager {
    private String employeeName;
    private int employeeId;
    private String designation;
    private String contactNumber;

    public Employee(int id, String createdDate, String updatedDate,
                    String companyName, String address, String phoneNumber, String email,
                    String departmentName, String departmentCode,
                    String managerName, String managerEmail, String phone,
                    String employeeName, int employeeId, String designation, String contactNumber)
            throws PayrollDataException {
        super(id, createdDate, updatedDate, companyName, address, phoneNumber, email,
              departmentName, departmentCode, managerName, managerEmail, phone);

        if (employeeName == null || employeeName.trim().isEmpty())
            throw new PayrollDataException("Employee name required");
        if (employeeId <= 0) throw new PayrollDataException("Employee ID must be >0");
        if (designation == null || designation.trim().isEmpty())
            throw new PayrollDataException("Designation required");
        if (contactNumber == null || !contactNumber.matches("\\d{10}"))
            throw new PayrollDataException("Contact number must be 10 digits");

        this.employeeName = employeeName.trim();
        this.employeeId = employeeId;
        this.designation = designation.trim();
        this.contactNumber = contactNumber.trim();
    }

    public String getEmployeeName() { return employeeName; }
    public int getEmployeeId() { return employeeId; }
    public String getDesignation() { return designation; }
    public String getContactNumber() { return contactNumber; }
}
