import java.sql.SQLException;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        EmployeeDAO dao = new EmployeeDAO();
        EmployeeService service = new EmployeeService();

        try {
            dao.createTable();
        } catch (SQLException e) {
            System.out.println("Database setup failed: " + e.getMessage());
            return;
        }

        try (Scanner sc = new Scanner(System.in)) {
            while (true) {
                System.out.println("""
                    \n========== EMPLOYEE MANAGEMENT SYSTEM ==========
                    1. Add Employee
                    2. View All Employees
                    3. Search Employee
                    4. Update Employee Details
                    5. Update Employee Salary
                    6. Delete Employee
                    7. Display Employees by Department
                    8. Display Highest Paid Employee
                    9. Display Average Salary
                    10. Exit
                    """);

                try {
                    System.out.print("Enter your choice: ");
                    int choice = Integer.parseInt(sc.nextLine());

                    switch (choice) {
                        case 1 -> {
                            System.out.print("Name: ");
                            String name = sc.nextLine();
                            System.out.print("Department: ");
                            String dept = sc.nextLine();
                            System.out.print("Email: ");
                            String email = sc.nextLine();
                            System.out.print("Salary: ");
                            double salary = Double.parseDouble(sc.nextLine());
                            if (salary < 0) throw new IllegalArgumentException();
                            service.add(new Employee(0, name, dept, email, salary));
                        }
                        case 2 -> service.viewAll();
                        case 3 -> service.search(readId(sc));
                        case 4 -> {
                            int id = readId(sc);
                            System.out.print("New name: ");
                            String name = sc.nextLine();
                            System.out.print("New department: ");
                            String dept = sc.nextLine();
                            System.out.print("New email: ");
                            service.update(id, name, dept, sc.nextLine());
                        }
                        case 5 -> {
                            int id = readId(sc);
                            System.out.print("New salary: ");
                            double salary = Double.parseDouble(sc.nextLine());
                            if (salary < 0) throw new IllegalArgumentException();
                            service.updateSalary(id, salary);
                        }
                        case 6 -> service.delete(readId(sc));
                        case 7 -> {
                            System.out.print("Department: ");
                            service.byDepartment(sc.nextLine());
                        }
                        case 8 -> service.highestPaid();
                        case 9 -> service.averageSalary();
                        case 10 -> {
                            System.out.println("Goodbye.");
                            return;
                        }
                        default -> System.out.println("Invalid menu choice.");
                    }
                } catch (NumberFormatException | IllegalArgumentException e) {
                    System.out.println("Invalid input. Please try again.");
                } catch (SQLException e) {
                    System.out.println("Database error: " + e.getMessage());
                }
            }
        }
    }

    private static int readId(Scanner sc) {
        System.out.print("Employee ID: ");
        return Integer.parseInt(sc.nextLine());
    }
}