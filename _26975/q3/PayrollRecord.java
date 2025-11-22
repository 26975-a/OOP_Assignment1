package _26975.q3;

public final class PayrollRecord extends Salary {

    public PayrollRecord(int id, String createdDate, String updatedDate,
                         String companyName, String address, String phoneNumber, String email,
                         String departmentName, String departmentCode,
                         String managerName, String managerEmail, String phone,
                         String employeeName, int employeeId, String designation, String contactNumber,
                         int totalDays, int presentDays, int leaveDays,
                         double housingAllowance, double transportAllowance,
                         double taxDeduction, double loanDeduction,
                         double basicSalary) throws PayrollDataException {
        super(id, createdDate, updatedDate, companyName, address, phoneNumber, email,
              departmentName, departmentCode, managerName, managerEmail, phone,
              employeeName, employeeId, designation, contactNumber,
              totalDays, presentDays, leaveDays,
              housingAllowance, transportAllowance,
              taxDeduction, loanDeduction,
              basicSalary);
    }

    public void calculateNetSalary() {
        System.out.println("===== Payroll Record =====");
        System.out.println("Company: " + getCompanyName() + "26975");
        System.out.println("Address: " + getAddress() + "26975");
        System.out.println("Phone: " + getPhoneNumber() + "26975");
        System.out.println("Email: " + getEmail() + "26975");
        System.out.println("--- Employee Details ---");
        System.out.println("Name: " + getEmployeeName() + "26975");
        System.out.println("ID: " + getEmployeeId() + "26975");
        System.out.println("Designation: " + getDesignation() + "26975");
        System.out.println("Contact: " + getContactNumber() + "26975");
        System.out.println("--- Salary Details ---");
        System.out.println("Basic Salary: " + getBasicSalary() + "26975");
        System.out.println("Allowances: " + getTotalAllowance() + "26975");
        System.out.println("Deductions: " + getTotalDeduction() + "26975");
        System.out.println("Gross Salary: " + getGrossSalary() + "26975");
        System.out.println("Net Salary: " + getNetSalary() + "26975");
    }
}