package Students;

public class Main {

    public static void main(String[] args) {

        student s1 = new student(
            101, "Chandana", 20, "CSE-AI", "chandana@gmail.com"
        );

        student s2 = new student(
            102, "Rahul", 21, "CSE", "rahul@gmail.com"
        );

        StudentDAO dao = new StudentDAO();

        dao.insertStudent(s1);
        dao.insertStudent(s2);

        System.out.println("Student Details:");

        dao.displayStudents();
    }
}