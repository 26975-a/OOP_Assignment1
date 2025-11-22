package _26975.q2;

public class Teacher extends Department {
    private String teacherName;
    private String subject;
    private String teacherEmail;
    private String phone;

    public Teacher(int id, String createdDate, String updatedDate,
                   String schoolName, String address, String phoneNumber, String email,
                   String departmentName, String departmentCode,
                   String teacherName, String subject, String teacherEmail, String phone)
            throws SchoolDataException {
        super(id, createdDate, updatedDate, schoolName, address, phoneNumber, email,
              departmentName, departmentCode);

        if (teacherName == null || teacherName.trim().isEmpty())
            throw new SchoolDataException("Teacher name required");
        if (subject == null || subject.trim().isEmpty())
            throw new SchoolDataException("Subject required");
        if (!isValidEmail(teacherEmail))
            throw new SchoolDataException("Invalid teacher email");
        if (phone == null || !phone.matches("\\d{10}"))
            throw new SchoolDataException("Teacher phone must be 10 digits");

        this.teacherName = teacherName.trim();
        this.subject = subject.trim();
        this.teacherEmail = teacherEmail.trim();
        this.phone = phone.trim();
    }

    private boolean isValidEmail(String e) {
        return e != null && e.contains("@") && e.indexOf('@') < e.lastIndexOf('.') && e.length() >= 5;
    }

    public String getTeacherName() { return teacherName; }
    public String getSubject() { return subject; }
    public String getTeacherEmail() { return teacherEmail; }
    public String getPhone() { return phone; }
}
