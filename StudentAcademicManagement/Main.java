
import java.util.*;


public class Main {

    public static void main(String[] args) throws Exception {

        StudentDAO dao = new StudentDAO();

        ArrayList<Student> students = dao.getStudents();
        ArrayList<StudentMarks> marksList = dao.getMarks();

        HashSet<String> departments = new HashSet<>();
        HashMap<Integer, String> studentMap = new HashMap<>();
        TreeSet<Integer> uniqueMarks = new TreeSet<>();

        for (Student s : students) {
            departments.add(s.getDepartment());
            studentMap.put(s.getId(), s.getName());
        }

        for (StudentMarks m : marksList) {
            uniqueMarks.add(m.getMarks());
        }

        System.out.println("ALL STUDENTS");

        for (Student s : students) {
            s.display();
        }

        System.out.println("\nSEARCH STUDENT");
        System.out.println(studentMap.get(1));

        System.out.println("\nUNIQUE DEPARTMENTS");
        System.out.println(departments);

        System.out.println("\nUNIQUE SORTED MARKS");
        System.out.println(uniqueMarks);

        int total = 0;

        for (StudentMarks m : marksList) {
            total += m.getMarks();
        }

        double average = marksList.isEmpty() ? 0 :
                (double) total / marksList.size();

        System.out.println("\nAVERAGE MARKS");
        System.out.println(average);

        System.out.println("\nSTUDENTS ABOVE 80");

        for (StudentMarks m : marksList) {
            if (m.getMarks() > 80) {
                System.out.println(studentMap.get(m.getStudentId())
                        + " | " + m.getSubject() + " | " + m.getMarks());
            }
        }

        System.out.println("\nUPDATE MARKS");

        int updateId = 1;
        int newMarks = 98;

        dao.updateMarks(updateId, newMarks);

        for (StudentMarks m : marksList) {
            if (m.getMarkId() == updateId) {
                m.setMarks(newMarks);
            }
        }

        uniqueMarks.clear();

        for (StudentMarks m : marksList) {
            uniqueMarks.add(m.getMarks());
        }

        System.out.println("Updated Marks: " + uniqueMarks);

        System.out.println("\nDELETE STUDENT");

        int deleteId = 4;

        dao.deleteStudent(deleteId);

        students.removeIf(s -> s.getId() == deleteId);
        marksList.removeIf(m -> m.getStudentId() == deleteId);
        studentMap.remove(deleteId);

        departments.clear();

        for (Student s : students) {
            departments.add(s.getDepartment());
        }

        uniqueMarks.clear();

        for (StudentMarks m : marksList) {
            uniqueMarks.add(m.getMarks());
        }

        System.out.println("\nFINAL ACADEMIC REPORT");

        for (Student s : students) {
            s.display();

            for (StudentMarks m : marksList) {
                if (m.getStudentId() == s.getId()) {
                    m.display();
                }
            }
        }

        System.out.println("Departments: " + departments);
        System.out.println("Unique Marks: " + uniqueMarks);
        System.out.println("Student Map: " + studentMap);
    }
}
