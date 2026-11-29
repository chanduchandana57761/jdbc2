package ExamManagement;

import java.sql.*;
import java.util.Scanner;

public class ResultDAO implements ResultOperations {

    Connection con;

    ResultDAO() throws Exception {
        con = DriverManager.getConnection(
            "jdbc:mysql://localhost:3306/examDB",
            "root",
            "Admin@123"
        );
    }

    public void insertResult(StudentResult s) throws Exception {
        String sql = "INSERT INTO exam_results VALUES(?,?,?,?,?,?)";
        PreparedStatement ps = con.prepareStatement(sql);

        ps.setInt(1, s.getResultId());
        ps.setInt(2, s.getStudentId());
        ps.setString(3, s.getStudentName());
        ps.setString(4, s.getSubject());
        ps.setInt(5, s.getMarks());
        ps.setString(6, s.getResult());

        ps.executeUpdate();
        System.out.println("Result Inserted Successfully");
    }

    public void retrieveResult(int id) throws Exception {
        String sql = "SELECT * FROM exam_results WHERE studentId=?";
        PreparedStatement ps = con.prepareStatement(sql);

        ps.setInt(1, id);
        ResultSet rs = ps.executeQuery();

        while (rs.next()) {
            StudentResult s = new StudentResult(
                rs.getInt("resultId"),
                rs.getInt("studentId"),
                rs.getString("studentName"),
                rs.getString("subject"),
                rs.getInt("marks")
            );

            s.displayDetails();
        }
    }

    public void updateMarks(int id, int marks) throws Exception {
        String result = marks >= 40 ? "Pass" : "Fail";

        String sql = "UPDATE exam_results SET marks=?, result=? WHERE resultId=?";
        PreparedStatement ps = con.prepareStatement(sql);

        ps.setInt(1, marks);
        ps.setString(2, result);
        ps.setInt(3, id);

        int rows = ps.executeUpdate();

        if (rows > 0)
            System.out.println("Marks Updated Successfully");
        else
            System.out.println("Result Not Found");
    }

    void deleteResult(int id) throws Exception {
        String sql = "DELETE FROM exam_results WHERE resultId=?";
        PreparedStatement ps = con.prepareStatement(sql);

        ps.setInt(1, id);

        int rows = ps.executeUpdate();

        if (rows > 0)
            System.out.println("Result Deleted Successfully");
        else
            System.out.println("Result Not Found");
    }

    void displayAbove80() throws Exception {
        String sql = "SELECT * FROM exam_results WHERE marks > 80";
        PreparedStatement ps = con.prepareStatement(sql);
        ResultSet rs = ps.executeQuery();

        while (rs.next()) {
            System.out.println(
                rs.getString("studentName") + " " +
                rs.getString("subject") + " " +
                rs.getInt("marks")
            );
        }
    }

    void averageMarks() throws Exception {
        String sql = "SELECT AVG(marks) AS average FROM exam_results";
        PreparedStatement ps = con.prepareStatement(sql);
        ResultSet rs = ps.executeQuery();

        if (rs.next()) {
            System.out.println("Average Marks: " + rs.getDouble("average"));
        }
    }

    void highestMarks() throws Exception {
        String sql = "SELECT MAX(marks) AS highest FROM exam_results";
        PreparedStatement ps = con.prepareStatement(sql);
        ResultSet rs = ps.executeQuery();

        if (rs.next()) {
            System.out.println("Highest Marks: " + rs.getInt("highest"));
        }
    }

    public static void main(String[] args) throws Exception {
        ResultOperations operations = new ResultDAO();
        ResultDAO dao = (ResultDAO) operations;

        Scanner sc = new Scanner(System.in);

        System.out.println("1. Insert Result");
        System.out.println("2. Retrieve Result");
        System.out.println("3. Update Marks");
        System.out.println("4. Display Above 80");
        System.out.println("5. Average Marks");
        System.out.println("6. Highest Marks");
        System.out.println("7. Delete Result");

        System.out.print("Enter Choice: ");
        int choice = sc.nextInt();
        sc.nextLine();

        switch (choice) {
            case 1:
                System.out.print("Result ID: ");
                int rid = sc.nextInt();

                System.out.print("Student ID: ");
                int sid = sc.nextInt();
                sc.nextLine();

                System.out.print("Student Name: ");
                String name = sc.nextLine();

                System.out.print("Subject: ");
                String subject = sc.nextLine();

                System.out.print("Marks: ");
                int marks = sc.nextInt();

                StudentResult s = new StudentResult(
                    rid, sid, name, subject, marks
                );

                operations.insertResult(s);
                break;

            case 2:
                System.out.print("Enter Student ID: ");
                operations.retrieveResult(sc.nextInt());
                break;

            case 3:
                System.out.print("Enter Result ID: ");
                int id = sc.nextInt();

                System.out.print("Enter New Marks: ");
                int newMarks = sc.nextInt();

                operations.updateMarks(id, newMarks);
                break;

            case 4:
                dao.displayAbove80();
                break;

            case 5:
                dao.averageMarks();
                break;

            case 6:
                dao.highestMarks();
                break;

            case 7:
                System.out.print("Enter Result ID: ");
                dao.deleteResult(sc.nextInt());
                break;

            default:
                System.out.println("Invalid Choice");
        }

        dao.con.close();
        sc.close();
    }
}
