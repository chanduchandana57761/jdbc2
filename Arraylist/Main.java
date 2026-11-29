package Arraylist;


import java.sql.*;
import java.util.*;

class Student {
    private int id, age;
    private String name, department;
    private double marks;

    Student(int id, String name, String department, int age, double marks) {
        this.id = id;
        this.name = name;
        this.department = department;
        this.age = age;
        this.marks = marks;
    }

    public int getId() { return id; }
    public String getDepartment() { return department; }
    public double getMarks() { return marks; }

    public void setMarks(double marks) {
        this.marks = marks;
    }

    public String toString() {
        return id + " " + name + " " + department + " " + age + " " + marks;
    }
}

public class Main {
    public static void main(String[] args) throws Exception {

        Scanner sc = new Scanner(System.in);
        ArrayList<Student> list = new ArrayList<>();

        Connection con = DriverManager.getConnection(
            "jdbc:mysql://localhost:3306/CollegeDB",
            "root", "Admin@123");

        while (true) {
            System.out.println("\n1.Display 2.Search 3.Department");
            System.out.println("4.Update Marks 5.Delete 6.Count 7.Exit");
            int ch = sc.nextInt();

            if (ch == 1) {
                list.clear();

                Statement st = con.createStatement();
                ResultSet rs = st.executeQuery("SELECT * FROM students");

                while (rs.next()) {
                    Student s = new Student(
                        rs.getInt(1),
                        rs.getString(2),
                        rs.getString(3),
                        rs.getInt(4),
                        rs.getDouble(5));

                    list.add(s);
                }

                for (Student s : list)
                    System.out.println(s);
            }

            else if (ch == 2) {
                System.out.print("Enter Student ID: ");
                int id = sc.nextInt();
                boolean found = false;

                for (Student s : list) {
                    if (s.getId() == id) {
                        System.out.println(s);
                        found = true;
                    }
                }

                if (!found)
                    System.out.println("Student Not Found");
            }

            else if (ch == 3) {
                System.out.print("Enter Department: ");
                String dept = sc.next();

                for (Student s : list) {
                    if (s.getDepartment().equalsIgnoreCase(dept))
                        System.out.println(s);
                }
            }

            else if (ch == 4) {
                System.out.print("Enter ID: ");
                int id = sc.nextInt();

                System.out.print("Enter New Marks: ");
                double marks = sc.nextDouble();

                PreparedStatement ps = con.prepareStatement(
                    "UPDATE students SET marks=? WHERE student_id=?");

                ps.setDouble(1, marks);
                ps.setInt(2, id);

                if (ps.executeUpdate() > 0) {
                    for (Student s : list) {
                        if (s.getId() == id)
                            s.setMarks(marks);
                    }
                    System.out.println("Marks Updated");
                } else {
                    System.out.println("Student Not Found");
                }
            }

            else if (ch == 5) {
                System.out.print("Enter ID: ");
                int id = sc.nextInt();

                PreparedStatement ps = con.prepareStatement(
                    "DELETE FROM students WHERE student_id=?");

                ps.setInt(1, id);

                if (ps.executeUpdate() > 0) {
                    list.removeIf(s -> s.getId() == id);
                    System.out.println("Student Deleted");
                } else {
                    System.out.println("Student Not Found");
                }
            }

            else if (ch == 6) {
                System.out.println("Total Students: " + list.size());
            }

            else if (ch == 7) {
                con.close();
                sc.close();
                break;
            }
        }
    }
}
