package _26975.q2;

public class Exam extends Course {
    private String examName;
    private double maxMarks;
    private String examDate;

    public Exam(int id, String createdDate, String updatedDate,
                String schoolName, String address, String phoneNumber, String email,
                String departmentName, String departmentCode,
                String teacherName, String subject, String teacherEmail, String phone,
                String studentName, int rollNumber, String grade, String contactNumber,
                String courseName, String courseCode, int creditHours,
                String examName, double maxMarks, String examDate) throws SchoolDataException {
        super(id, createdDate, updatedDate, schoolName, address, phoneNumber, email,
              departmentName, departmentCode, teacherName, subject, teacherEmail, phone,
              studentName, rollNumber, grade, contactNumber,
              courseName, courseCode, creditHours);

        if (examName == null || examName.trim().isEmpty())
            throw new SchoolDataException("Exam name required");
        if (maxMarks <= 0) throw new SchoolDataException("Max marks must be >0");
        if (examDate == null || examDate.trim().isEmpty())
            throw new SchoolDataException("Exam date required");

        this.examName = examName.trim();
        this.maxMarks = maxMarks;
        this.examDate = examDate.trim();
    }

    public String getExamName() { return examName; }
    public double getMaxMarks() { return maxMarks; }
    public String getExamDate() { return examDate; }
}
