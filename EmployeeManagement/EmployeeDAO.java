package EmployeeManagement;
import java.sql.*;
import java.util.Scanner;

public class EmployeeDAO {

    Connection con;

    EmployeeDAO() throws Exception {
        con = DriverManager.getConnection(
            "jdbc:mysql://localhost:3306/employeeDB",
            "root",
            "your_password"
        );
    }

    void addEmployee(Employee e) throws Exception {
        String type = e instanceof Developer ? "Developer" :
                      e instanceof Tester ? "Tester" : "Manager";

        String sql = "INSERT INTO employees VALUES(?,?,?,?,?)";
        PreparedStatement ps = con.prepareStatement(sql);

        ps.setInt(1, e.getEmployeeId());
        ps.setString(2, e.getEmployeeName());
        ps.setDouble(3, e.getSalary());
        ps.setInt(4, e.getDepartment().getDepartmentId());
        ps.setString(5, type);

        ps.executeUpdate();
        System.out.println("Employee Added Successfully");
    }

    void displayDepartmentWise() throws Exception {
        String sql = "SELECT d.departmentName, e.employeeName, e.salary " +
                     "FROM employees e JOIN departments d " +
                     "ON e.departmentId = d.departmentId " +
                     "ORDER BY d.departmentName";

        PreparedStatement ps = con.prepareStatement(sql);
        ResultSet rs = ps.executeQuery();

        while (rs.next()) {
            System.out.println(
                rs.getString("departmentName") + " " +
                rs.getString("employeeName") + " " +
                rs.getDouble("salary")
            );
        }
    }

    void searchEmployee(int id) throws Exception {
        String sql = "SELECT * FROM employees WHERE employeeId=?";
        PreparedStatement ps = con.prepareStatement(sql);

        ps.setInt(1, id);
        ResultSet rs = ps.executeQuery();

        if (rs.next()) {
            System.out.println("Employee ID: " + rs.getInt("employeeId"));
            System.out.println("Name: " + rs.getString("employeeName"));
            System.out.println("Salary: " + rs.getDouble("salary"));
            System.out.println("Department ID: " + rs.getInt("departmentId"));
            System.out.println("Type: " + rs.getString("employeeType"));
        } else {
            System.out.println("Employee Not Found");
        }
    }

    void displayEmployeeNames() throws Exception {
        String sql = "SELECT e.employeeName, d.departmentName " +
                     "FROM employees e JOIN departments d " +
                     "ON e.departmentId = d.departmentId";

        PreparedStatement ps = con.prepareStatement(sql);
        ResultSet rs = ps.executeQuery();

        while (rs.next()) {
            System.out.println(
                rs.getString("employeeName") + " - " +
                rs.getString("departmentName")
            );
        }
    }

    void calculateBonuses() throws Exception {
        String sql = "SELECT * FROM employees";
        PreparedStatement ps = con.prepareStatement(sql);
        ResultSet rs = ps.executeQuery();

        while (rs.next()) {
            Department d = new Department(
                rs.getInt("departmentId"), ""
            );

            String type = rs.getString("employeeType");

            Employee e;

            if (type.equals("Developer")) {
                e = new Developer(
                    rs.getInt("employeeId"),
                    rs.getString("employeeName"),
                    rs.getDouble("salary"), d
                );
            } else if (type.equals("Tester")) {
                e = new Tester(
                    rs.getInt("employeeId"),
                    rs.getString("employeeName"),
                    rs.getDouble("salary"), d
                );
            } else {
                e = new Manager(
                    rs.getInt("employeeId"),
                    rs.getString("employeeName"),
                    rs.getDouble("salary"), d
                );
            }

            System.out.println(
                e.getEmployeeName() + " Bonus: " +
                e.calculateBonus()
            );
        }
    }

    public static void main(String[] args) throws Exception {
        EmployeeDAO dao = new EmployeeDAO();
        Scanner sc = new Scanner(System.in);

        System.out.println("1. Add Developer");
        System.out.println("2. Add Tester");
        System.out.println("3. Add Manager");
        System.out.println("4. Display Department Wise");
        System.out.println("5. Search Employee");
        System.out.println("6. Display Employee and Department");
        System.out.println("7. Calculate Bonuses");

        System.out.print("Enter Choice: ");
        int choice = sc.nextInt();
        sc.nextLine();

        if (choice >= 1 && choice <= 3) {
            System.out.print("Employee ID: ");
            int id = sc.nextInt();
            sc.nextLine();

            System.out.print("Employee Name: ");
            String name = sc.nextLine();

            System.out.print("Salary: ");
            double salary = sc.nextDouble();

            int deptId = choice;

            String deptName = choice == 1 ? "Development" :
                              choice == 2 ? "Testing" : "Management";

            Department d = new Department(deptId, deptName);

            Employee e;

            if (choice == 1)
                e = new Developer(id, name, salary, d);
            else if (choice == 2)
                e = new Tester(id, name, salary, d);
            else
                e = new Manager(id, name, salary, d);

            dao.addEmployee(e);
            System.out.println("Bonus: " + e.calculateBonus());
        }

        else if (choice == 4) {
            dao.displayDepartmentWise();
        }

        else if (choice == 5) {
            System.out.print("Enter Employee ID: ");
            dao.searchEmployee(sc.nextInt());
        }

        else if (choice == 6) {
            dao.displayEmployeeNames();
        }

        else if (choice == 7) {
            dao.calculateBonuses();
        }

        else {
            System.out.println("Invalid Choice");
        }

        dao.con.close();
        sc.close();
    }
}
