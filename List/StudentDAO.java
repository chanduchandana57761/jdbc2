package List;



import java.util.*;

import List.StudentDAO;
import List.Student;
import List.StudentMarks;



public class StudentDAO {

    public ArrayList<Student> getStudents() throws Exception {

        ArrayList<Student> list = new ArrayList<>();

        Connection con = DBConnection.getConnection();

        String sql = "SELECT * FROM students";
        PreparedStatement ps = con.prepareStatement(sql);

        ResultSet rs = ps.executeQuery();

        while (rs.next()) {
            Student s = new Student(
                rs.getInt("student_id"),
                rs.getString("student_name"),
                rs.getString("department"),
                rs.getInt("age")
            );

            list.add(s);
        }

        con.close();
        return list;
    }

    public ArrayList<StudentMarks> getMarks() throws Exception {

        ArrayList<StudentMarks> list = new ArrayList<>();

        Connection con = DBConnection.getConnection();

        String sql = "SELECT * FROM marks";
        PreparedStatement ps = con.prepareStatement(sql);

        ResultSet rs = ps.executeQuery();

        while (rs.next()) {
            StudentMarks m = new StudentMarks(
                rs.getInt("mark_id"),
                rs.getInt("student_id"),
                rs.getString("subject"),
                rs.getInt("marks")
            );

            list.add(m);
        }

        con.close();
        return list;
    }

    public void addStudent(Student s) throws Exception {

        Connection con = DBConnection.getConnection();

        String sql = "INSERT INTO students VALUES(?,?,?,?)";

        PreparedStatement ps = con.prepareStatement(sql);

        ps.setInt(1, s.getStudentId());
        ps.setString(2, s.getStudentName());
        ps.setString(3, s.getDepartment());
        ps.setInt(4, s.getAge());

        ps.executeUpdate();
        con.close();

        System.out.println("Student Added Successfully");
    }

    public void updateMarks(int markId, int newMarks)
            throws Exception {

        Connection con = DBConnection.getConnection();

        String sql = "UPDATE marks SET marks=? WHERE mark_id=?";

        PreparedStatement ps = con.prepareStatement(sql);

        ps.setInt(1, newMarks);
        ps.setInt(2, markId);

        int result = ps.executeUpdate();

        if (result > 0)
            System.out.println("Marks Updated Successfully");
        else
            System.out.println("Mark ID Not Found");

        con.close();
    }

    public void deleteStudent(int studentId) throws Exception {

        Connection con = DBConnection.getConnection();

        String sql = "DELETE FROM students WHERE student_id=?";

        PreparedStatement ps = con.prepareStatement(sql);

        ps.setInt(1, studentId);

        int result = ps.executeUpdate();

        if (result > 0)
            System.out.println("Student Deleted Successfully");
        else
            System.out.println("Student Not Found");

        con.close();
    }
}
