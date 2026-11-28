public class Employee {
    int id;
    String name, department, email;
    double salary;

    public Employee(int id, String name, String department,
                    String email, double salary) {
        this.id = id;
        this.name = name;
        this.department = department;
        this.email = email;
        this.salary = salary;
    }

    public String toString() {
        return id + " | " + name + " | " + department + " | " +
               email + " | " + salary;
    }
}