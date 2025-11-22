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
        System.out.println("Company: " + getCompanyName());
        System.out.println("Address: " + getAddress());
        System.out.println("Phone: " + getPhoneNumber());
        System.out.println("Email: " + getEmail());
        System.out.println("--- Employee Details ---");
        System.out.println("Name: " + getEmployeeName());
        System.out.println("ID: " + getEmployeeId());
        System.out.println("Designation: " + getDesignation());
        System.out.println("Contact: " + getContactNumber());
        System.out.println("--- Salary Details ---");
        System.out.println("Basic Salary: " + getBasicSalary());
        System.out.println("Allowances: " + getTotalAllowance());
        System.out.println("Deductions: " + getTotalDeduction());
        System.out.println("Gross Salary: " + getGrossSalary());
        System.out.println("Net Salary: " + getNetSalary());
    }
}