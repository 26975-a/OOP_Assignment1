package _26975.q2;

public class Course extends Student {
    private String courseName;
    private String courseCode;
    private int creditHours;

    public Course(int id, String createdDate, String updatedDate,
                  String schoolName, String address, String phoneNumber, String email,
                  String departmentName, String departmentCode,
                  String teacherName, String subject, String teacherEmail, String phone,
                  String studentName, int rollNumber, String grade, String contactNumber,
                  String courseName, String courseCode, int creditHours)
            throws SchoolDataException {
        super(id, createdDate, updatedDate, schoolName, address, phoneNumber, email,
              departmentName, departmentCode, teacherName, subject, teacherEmail, phone,
              studentName, rollNumber, grade, contactNumber);

        if (courseName == null || courseName.trim().isEmpty())
            throw new SchoolDataException("Course name required");
        if (courseCode == null || !courseCode.matches("[A-Za-z0-9]{3,}"))
            throw new SchoolDataException("Course code must be alphanumeric ≥3 chars");
        if (creditHours <= 0) throw new SchoolDataException("Credit hours must be >0");

        this.courseName = courseName.trim();
        this.courseCode = courseCode.trim();
        this.creditHours = creditHours;
    }

    public String getCourseName() { return courseName; }
    public String getCourseCode() { return courseCode; }
    public int getCreditHours() { return creditHours; }
}
