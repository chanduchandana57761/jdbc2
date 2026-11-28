import java.sql.SQLException;
import java.util.List;

public class EmployeeService {
    private final EmployeeDAO dao = new EmployeeDAO();

    public void add(Employee e) throws SQLException {
        message(dao.add(e), "Employee added.", "Add failed.");
    }

    public void viewAll() throws SQLException {
        print(dao.getAll());
    }

    public void search(int id) throws SQLException {
        Employee e = dao.search(id);
        System.out.println(e == null ? "Employee not found." : e);
    }

    public void update(int id, String name, String dept, String email)
            throws SQLException {
        message(dao.update(id, name, dept, email),
                "Employee updated.", "Employee not found.");
    }

    public void updateSalary(int id, double salary) throws SQLException {
        message(dao.updateSalary(id, salary),
                "Salary updated.", "Employee not found.");
    }

    public void delete(int id) throws SQLException {
        message(dao.delete(id), "Employee deleted.", "Employee not found.");
    }

    public void byDepartment(String dept) throws SQLException {
        print(dao.byDepartment(dept));
    }

    public void highestPaid() throws SQLException {
        Employee e = dao.highestPaid();
        System.out.println(e == null ? "No employees found." : e);
    }

    public void averageSalary() throws SQLException {
        Double avg = dao.averageSalary();
        System.out.println(avg == null ? "No employees found." :
                           "Average salary: " + avg);
    }

    private void print(List<Employee> list) {
        if (list.isEmpty()) System.out.println("No employees found.");
        else list.forEach(System.out::println);
    }

    private void message(boolean success, String yes, String no) {
        System.out.println(success ? yes : no);
    }
}