package task3;

import java.util.LinkedList;

public class Student{
    private String studentName;
    private String studentID;
    private String enrolledLesson;

    public Student(String studentName, String studentID, String enrolledLesson) {
        this.studentName = studentName;
        this.studentID = studentID;
        this.enrolledLesson = enrolledLesson;
    }

    public String getStudentName() {
        return studentName;
    }

    public void setStudentName(String studentName) {
        this.studentName = studentName;
    }

    public String getStudentID() {
        return studentID;
    }

    public void setStudentID(String studentID) {
        this.studentID = studentID;
    }

    public String getEnrolledLesson() {
        return enrolledLesson;
    }

    public void setEnrolledLesson(String enrolledLesson) {
        this.enrolledLesson = enrolledLesson;
    }

    @Override
    public String toString() {
        return "Student{" +
                "studentName='" + studentName + '\'' +
                ", studentID='" + studentID + '\'' +
                ", enrolledLesson='" + enrolledLesson + '\'' +
                '}';
    }


}
