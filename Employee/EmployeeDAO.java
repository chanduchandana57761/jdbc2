package Employee;

import java.sql.*;

public class EmployeeDAO {

    public void insertEmployee(Employee e) {

        try {
            Connection con = DBConnection.getConnection();

            String sql = "INSERT INTO employees VALUES (?, ?, ?, ?, ?)";

            PreparedStatement ps = con.prepareStatement(sql);

            ps.setInt(1, e.getEmployeeId());
            ps.setString(2, e.getEmployeeName());
            ps.setString(3, e.getDesignation());
            ps.setDouble(4, e.getSalary());
            ps.setString(5, e.getDepartment());

            ps.executeUpdate();

            System.out.println("Employee Inserted Successfully");

            con.close();

        } catch (Exception ex) {
            System.out.println(ex);
        }
    }

    public void searchEmployee(int id) {

        try {
            Connection con = DBConnection.getConnection();

            String sql = "SELECT * FROM employees WHERE employeeId = ?";

            PreparedStatement ps = con.prepareStatement(sql);

            ps.setInt(1, id);

            ResultSet rs = ps.executeQuery();

            if (rs.next()) {
                System.out.println("Employee ID: " + rs.getInt("employeeId"));
                System.out.println("Name: " + rs.getString("employeeName"));
                System.out.println("Designation: " + rs.getString("designation"));
                System.out.println("Salary: " + rs.getDouble("salary"));
                System.out.println("Department: " + rs.getString("department"));
            } else {
                System.out.println("Employee Not Found");
            }

            con.close();

        } catch (Exception ex) {
            System.out.println(ex);
        }
    }

    public void updateSalary(int id, double newSalary) {

        try {
            Connection con = DBConnection.getConnection();

            String sql = "UPDATE employees SET salary = ? WHERE employeeId = ?";

            PreparedStatement ps = con.prepareStatement(sql);

            ps.setDouble(1, newSalary);
            ps.setInt(2, id);

            int result = ps.executeUpdate();

            if (result > 0) {
                System.out.println("Salary Updated Successfully");
            } else {
                System.out.println("Employee Not Found");
            }

            con.close();

        } catch (Exception ex) {
            System.out.println(ex);
        }
    }

    public void updateSalary(int id, double percentage, boolean isPercentage) {

        try {
            Connection con = DBConnection.getConnection();

            String sql = "UPDATE employees SET salary = salary + (salary * ? / 100) WHERE employeeId = ?";

            PreparedStatement ps = con.prepareStatement(sql);

            ps.setDouble(1, percentage);
            ps.setInt(2, id);

            int result = ps.executeUpdate();

            if (result > 0) {
                System.out.println("Salary Increased Successfully");
            } else {
                System.out.println("Employee Not Found");
            }

            con.close();

        } catch (Exception ex) {
            System.out.println(ex);
        }
    }
}
