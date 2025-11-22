package _26975.q2;

public class Student extends Teacher {
    private String studentName;
    private int rollNumber;
    private String grade;
    private String contactNumber;

    public Student(int id, String createdDate, String updatedDate,
                   String schoolName, String address, String phoneNumber, String email,
                   String departmentName, String departmentCode,
                   String teacherName, String subject, String teacherEmail, String phone,
                   String studentName, int rollNumber, String grade, String contactNumber)
            throws SchoolDataException {
        super(id, createdDate, updatedDate, schoolName, address, phoneNumber, email,
              departmentName, departmentCode, teacherName, subject, teacherEmail, phone);

        if (studentName == null || studentName.trim().isEmpty())
            throw new SchoolDataException("Student name required");
        if (rollNumber <= 0) throw new SchoolDataException("Roll number must be >0");
        if (grade == null || grade.trim().isEmpty())
            throw new SchoolDataException("Grade required");
        if (contactNumber == null || !contactNumber.matches("\\d{10}"))
            throw new SchoolDataException("Contact number must be 10 digits");

        this.studentName = studentName.trim();
        this.rollNumber = rollNumber;
        this.grade = grade.trim();
        this.contactNumber = contactNumber.trim();
    }

    public String getStudentName() { return studentName; }
    public int getRollNumber() { return rollNumber; }
    public String getGrade() { return grade; }
    public String getContactNumber() { return contactNumber; }
}