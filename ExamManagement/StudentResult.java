package ExamManagement;

public class StudentResult {
    private int resultId;
    private int studentId;
    private String studentName;
    private String subject;
    private int marks;
    private String result;

    public StudentResult(int resultId, int studentId, String studentName,
                         String subject, int marks) {
        this.resultId = resultId;
        this.studentId = studentId;
        this.studentName = studentName;
        this.subject = subject;
        this.marks = marks;
        this.result = marks >= 40 ? "Pass" : "Fail";
    }

    public int getResultId() {
        return resultId;
    }

    public int getStudentId() {
        return studentId;
    }

    public String getStudentName() {
        return studentName;
    }

    public String getSubject() {
        return subject;
    }

    public int getMarks() {
        return marks;
    }

    public String getResult() {
        return result;
    }

    public void setMarks(int marks) {
        this.marks = marks;
        this.result = marks >= 40 ? "Pass" : "Fail";
    }

    public void setStudentName(String name) {
        this.studentName = name;
    }

    public void displayDetails() {
        System.out.println(resultId + " " + studentId + " " +
            studentName + " " + subject + " " + marks + " " + result);
    }
}