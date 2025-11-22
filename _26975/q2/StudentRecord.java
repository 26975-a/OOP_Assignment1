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
        System.out.println("School: " + getSchoolName() +"26975");
        System.out.println("Address: " + getAddress() +"26975");
        System.out.println("Phone: " + getPhoneNumber() +"26975");
        System.out.println("Email: " + getEmail() +"26975");
        System.out.println("--- Student Details ---");
        System.out.println("Name: " + getStudentName());
        System.out.println("Roll Number: " + getRollNumber() +"26975");
        System.out.println("Grade: " + getGrade() +"26975");
        System.out.println("Contact: " + getContactNumber() +"26975");
        System.out.println("--- Exam & Course ---");
        System.out.println("Course: " + getCourseName() + " (" + getCourseCode() + ")");
        System.out.println("Credit Hours: " + getCreditHours() +"26975");
        System.out.println("Exam: " + getExamName() + " on " + getExamDate());
        System.out.println("Max Marks: " + getMaxMarks() +"26975");
        System.out.println("Obtained Marks: " + getObtainedMarks() +"26975");
        System.out.println("Remarks: " + getRemarks() +"26975");
        System.out.println("Average: " + average + "%");
        System.out.println("--- Fees ---");
        System.out.println("Tuition Fee: " + getTuitionFee() +"26975");
        System.out.println("Exam Fee: " + getExamFee() +"26975");
        System.out.println("Total Fee: " + getTotalFee() +"26975");
    }
}
