package _26975.q2;

public final class StudentRecord extends Fee {

    public StudentRecord(int id, String createdDate, String updatedDate,
                         String schoolName, String address, String phoneNumber, String email,
                         String departmentName, String departmentCode,
                         String teacherName, String subject, String teacherEmail, String phone,
                         String studentName, int rollNumber, String grade, String contactNumber,
                         String courseName, String courseCode, int creditHours,
                         String examName, double maxMarks, String examDate,
                         double obtainedMarks, String remarks,
                         double tuitionFee, double examFee) throws SchoolDataException {
        super(id, createdDate, updatedDate, schoolName, address, phoneNumber, email,
              departmentName, departmentCode, teacherName, subject, teacherEmail, phone,
              studentName, rollNumber, grade, contactNumber,
              courseName, courseCode, creditHours,
              examName, maxMarks, examDate,
              obtainedMarks, remarks,
              tuitionFee, examFee);
    }

    public void calculateAverageMarks() {
        double average = (getObtainedMarks() / getMaxMarks()) * 100;
        System.out.println("===== Student Record =====");
        System.out.println("School: " + getSchoolName());
        System.out.println("Address: " + getAddress());
        System.out.println("Phone: " + getPhoneNumber());
        System.out.println("Email: " + getEmail());
        System.out.println("--- Student Details ---");
        System.out.println("Name: " + getStudentName());
        System.out.println("Roll Number: " + getRollNumber());
        System.out.println("Grade: " + getGrade());
        System.out.println("Contact: " + getContactNumber());
        System.out.println("--- Exam & Course ---");
        System.out.println("Course: " + getCourseName() + " (" + getCourseCode() + ")");
        System.out.println("Credit Hours: " + getCreditHours());
        System.out.println("Exam: " + getExamName() + " on " + getExamDate());
        System.out.println("Max Marks: " + getMaxMarks());
        System.out.println("Obtained Marks: " + getObtainedMarks());
        System.out.println("Remarks: " + getRemarks());
        System.out.println("Average: " + average + "%");
        System.out.println("--- Fees ---");
        System.out.println("Tuition Fee: " + getTuitionFee());
        System.out.println("Exam Fee: " + getExamFee());
        System.out.println("Total Fee: " + getTotalFee());
    }
}
