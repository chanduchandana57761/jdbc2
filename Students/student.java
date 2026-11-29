package Students;

public class student {
    

    private int studentId;
    private String studentName;
    private int age;
    private String department;
    private String email;

    public student(int studentId, String studentName, int age,
                   String department, String email) {

        this.studentId = studentId;
        this.studentName = studentName;
        this.age = age;
        this.department = department;
        this.email = email;
    }

    public int getstudentId() {
        return studentId;
    }

    public String getstudentName() {
        return studentName;
    }

    public int getAge() {
        return age;
    }

    public String getDepartment() {
        return department;
    }

    public String getEmail() {
        return email;
    }

    public void setstudentName(String studentName) {
        this.studentName = studentName;
    }
}