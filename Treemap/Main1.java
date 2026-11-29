package Treemap;



import java.sql.*;
import java.util.*;

public class Main1 {
    public static void main(String[] args) throws Exception {

        Scanner sc = new Scanner(System.in);
        TreeMap<Integer, Double> map = new TreeMap<>();

        Connection con = DriverManager.getConnection(
            "jdbc:mysql://localhost:3306/CompanyDB",
            "root", "Admin@123");

        while (true) {
            System.out.println("\n1.Display 2.Search 3.Highest Salary");
            System.out.println("4.Lowest Salary 5.Average 6.Above 50000");
            System.out.println("7.Update Salary 8.Exit");

            int ch = sc.nextInt();

            if (ch == 1) {
                map.clear();

                Statement st = con.createStatement();
                ResultSet rs = st.executeQuery("SELECT * FROM employees");

                while (rs.next()) {
                    map.put(rs.getInt("employee_id"),
                            rs.getDouble("salary"));
                }

                for (Map.Entry<Integer, Double> e : map.entrySet())
                    System.out.println(e.getKey() + " " + e.getValue());
            }

            else if (ch == 2) {
                System.out.print("Enter Employee ID: ");
                int id = sc.nextInt();

                if (map.containsKey(id))
                    System.out.println("Salary: " + map.get(id));
                else
                    System.out.println("Employee Not Found");
            }

            else if (ch == 3) {
                if (!map.isEmpty())
                    System.out.println("Highest Salary: " +
                        Collections.max(map.values()));
                else
                    System.out.println("No Employees");
            }

            else if (ch == 4) {
                if (!map.isEmpty())
                    System.out.println("Lowest Salary: " +
                        Collections.min(map.values()));
                else
                    System.out.println("No Employees");
            }

            else if (ch == 5) {
                if (!map.isEmpty()) {
                    double total = 0;

                    for (double s : map.values())
                        total += s;

                    System.out.println("Average Salary: " +
                        total / map.size());
                } else {
                    System.out.println("No Employees");
                }
            }

            else if (ch == 6) {
                for (Map.Entry<Integer, Double> e : map.entrySet()) {
                    if (e.getValue() > 50000)
                        System.out.println(e.getKey() + " " + e.getValue());
                }
            }

            else if (ch == 7) {
                System.out.print("Enter Employee ID: ");
                int id = sc.nextInt();

                System.out.print("Enter New Salary: ");
                double salary = sc.nextDouble();

                PreparedStatement ps = con.prepareStatement(
                    "UPDATE employees SET salary=? WHERE employee_id=?");

                ps.setDouble(1, salary);
                ps.setInt(2, id);

                if (ps.executeUpdate() > 0) {
                    map.put(id, salary);
                    System.out.println("Salary Updated");
                } else {
                    System.out.println("Employee Not Found");
                }
            }

            else if (ch == 8) {
                con.close();
                sc.close();
                break;
            }

            else {
                System.out.println("Invalid Choice");
            }
        }
    }
}

    

