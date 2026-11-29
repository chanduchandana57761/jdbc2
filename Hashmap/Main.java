package Hashmap;


import java.sql.*;
import java.util.*;

class Employee {
    int id;
    String name, department;
    double salary;

    Employee(int id, String name, String department, double salary) {
        this.id = id;
        this.name = name;
        this.department = department;
        this.salary = salary;
    }

    public String toString() {
        return id + " " + name + " " + department + " " + salary;
    }
}

public class Main {
    public static void main(String[] args) throws Exception {

        Scanner sc = new Scanner(System.in);
        HashMap<Integer, Employee> map = new HashMap<>();

        Connection con = DriverManager.getConnection(
            "jdbc:mysql://localhost:3306/CompanyDB",
            "root", "Admin@123");

        while (true) {
            System.out.println("\n1.Add 2.Display 3.Search 4.Check ID");
            System.out.println("5.Update Salary 6.Delete 7.Department 8.Exit");
            int ch = sc.nextInt();

            if (ch == 1) {
                System.out.print("Enter ID: ");
                int id = sc.nextInt();

                System.out.print("Enter Name: ");
                String name = sc.next();

                System.out.print("Enter Department: ");
                String dept = sc.next();

                System.out.print("Enter Salary: ");
                double salary = sc.nextDouble();

                PreparedStatement ps = con.prepareStatement(
                    "INSERT INTO employees VALUES(?,?,?,?)");

                ps.setInt(1, id);
                ps.setString(2, name);
                ps.setString(3, dept);
                ps.setDouble(4, salary);

                ps.executeUpdate();

                map.put(id, new Employee(id, name, dept, salary));
                System.out.println("Employee Added");
            }

            else if (ch == 2) {
                map.clear();

                Statement st = con.createStatement();
                ResultSet rs = st.executeQuery("SELECT * FROM employees");

                while (rs.next()) {
                    Employee e = new Employee(
                        rs.getInt(1),
                        rs.getString(2),
                        rs.getString(3),
                        rs.getDouble(4));

                    map.put(e.id, e);
                }

                for (Map.Entry<Integer, Employee> entry : map.entrySet())
                    System.out.println(entry.getKey() + " " + entry.getValue());
            }

            else if (ch == 3) {
                System.out.print("Enter ID: ");
                int id = sc.nextInt();

                Employee e = map.get(id);

                if (e != null)
                    System.out.println(e);
                else
                    System.out.println("Employee Not Found");
            }

            else if (ch == 4) {
                System.out.print("Enter ID: ");
                int id = sc.nextInt();

                System.out.println(map.containsKey(id) ? "ID Exists" : "ID Not Found");
            }

            else if (ch == 5) {
                System.out.print("Enter ID: ");
                int id = sc.nextInt();

                System.out.print("Enter New Salary: ");
                double salary = sc.nextDouble();

                PreparedStatement ps = con.prepareStatement(
                    "UPDATE employees SET salary=? WHERE employee_id=?");

                ps.setDouble(1, salary);
                ps.setInt(2, id);

                if (ps.executeUpdate() > 0) {
                    Employee e = map.get(id);

                    if (e != null)
                        e.salary = salary;

                    System.out.println("Salary Updated");
                } else {
                    System.out.println("Employee Not Found");
                }
            }

            else if (ch == 6) {
                System.out.print("Enter ID: ");
                int id = sc.nextInt();

                PreparedStatement ps = con.prepareStatement(
                    "DELETE FROM employees WHERE employee_id=?");

                ps.setInt(1, id);

                if (ps.executeUpdate() > 0) {
                    map.remove(id);
                    System.out.println("Employee Deleted");
                } else {
                    System.out.println("Employee Not Found");
                }
            }

            else if (ch == 7) {
                System.out.print("Enter Department: ");
                String dept = sc.next();

                for (Employee e : map.values()) {
                    if (e.department.equalsIgnoreCase(dept))
                        System.out.println(e);
                }
            }

            else if (ch == 8) {
                con.close();
                sc.close();
                break;
            }
        }
    }
}
