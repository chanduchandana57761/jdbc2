package Employee;

public class Main {

    public static void main(String[] args) {

        Employee e1 = new Employee(
            101, "Chandana", "Java Developer",
            30000, "IT"
        );

        Employee e2 = new Employee(
            102, "Rahul", "Tester",
            25000, "Testing"
        );

        EmployeeDAO dao = new EmployeeDAO();

        dao.insertEmployee(e1);
        dao.insertEmployee(e2);

        System.out.println("\nSearch Employee:");

        dao.searchEmployee(101);

        System.out.println("\nUpdate Salary:");

        dao.updateSalary(101, 35000);

        System.out.println("\nIncrease Salary by Percentage:");

        dao.updateSalary(102, 10, true);

        System.out.println("\nUpdated Employee Details:");

        dao.searchEmployee(101);
        dao.searchEmployee(102);
    }
}
