import java.sql.*;
import java.util.*;

public class EmployeeDAO {
    public void createTable() throws SQLException {
        String sql = "CREATE TABLE IF NOT EXISTS employees (" +
            "id INT PRIMARY KEY AUTO_INCREMENT, name VARCHAR(100), " +
            "department VARCHAR(100), email VARCHAR(150), salary DECIMAL(10,2))";

        try (Connection con = DBConnection.getConnection();
             Statement st = con.createStatement()) {
            st.executeUpdate(sql);
        }
    }

    public boolean add(Employee e) throws SQLException {
        String sql = "INSERT INTO employees(name, department, email, salary) " +
                     "VALUES (?, ?, ?, ?)";
        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setString(1, e.name);
            ps.setString(2, e.department);
            ps.setString(3, e.email);
            ps.setDouble(4, e.salary);
            return ps.executeUpdate() > 0;
        }
    }

    public List<Employee> getAll() throws SQLException {
        List<Employee> list = new ArrayList<>();
        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps =
                 con.prepareStatement("SELECT * FROM employees");
             ResultSet rs = ps.executeQuery()) {
            while (rs.next()) list.add(read(rs));
        }
        return list;
    }

    public Employee search(int id) throws SQLException {
        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps =
                 con.prepareStatement("SELECT * FROM employees WHERE id=?")) {
            ps.setInt(1, id);
            try (ResultSet rs = ps.executeQuery()) {
                return rs.next() ? read(rs) : null;
            }
        }
    }

    public boolean update(int id, String name, String department,
                          String email) throws SQLException {
        String sql = "UPDATE employees SET name=?, department=?, email=? WHERE id=?";
        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setString(1, name);
            ps.setString(2, department);
            ps.setString(3, email);
            ps.setInt(4, id);
            return ps.executeUpdate() > 0;
        }
    }

    public boolean updateSalary(int id, double salary) throws SQLException {
        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(
                 "UPDATE employees SET salary=? WHERE id=?")) {
            ps.setDouble(1, salary);
            ps.setInt(2, id);
            return ps.executeUpdate() > 0;
        }
    }

    public boolean delete(int id) throws SQLException {
        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps =
                 con.prepareStatement("DELETE FROM employees WHERE id=?")) {
            ps.setInt(1, id);
            return ps.executeUpdate() > 0;
        }
    }

    public List<Employee> byDepartment(String department) throws SQLException {
        List<Employee> list = new ArrayList<>();
        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(
                 "SELECT * FROM employees WHERE department=?")) {
            ps.setString(1, department);
            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) list.add(read(rs));
            }
        }
        return list;
    }

    public Employee highestPaid() throws SQLException {
        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(
                 "SELECT * FROM employees ORDER BY salary DESC LIMIT 1");
             ResultSet rs = ps.executeQuery()) {
            return rs.next() ? read(rs) : null;
        }
    }

    public Double averageSalary() throws SQLException {
        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(
                 "SELECT AVG(salary) FROM employees");
             ResultSet rs = ps.executeQuery()) {
            rs.next();
            double average = rs.getDouble(1);
            return rs.wasNull() ? null : average;
        }
    }

    private Employee read(ResultSet rs) throws SQLException {
        return new Employee(rs.getInt("id"), rs.getString("name"),
            rs.getString("department"), rs.getString("email"),
            rs.getDouble("salary"));
    }
}