package Employee;
class Employee {

    private int employeeId;
    private String employeeName;
    private String designation;
    private double salary;
    private String department;

    public Employee(int employeeId, String employeeName,
                    String designation, double salary,
                    String department) {

        this.employeeId = employeeId;
        this.employeeName = employeeName;
        this.designation = designation;
        this.salary = salary;
        this.department = department;
    }

    public Employee() {
    }

    public int getEmployeeId() {
        return employeeId;
    }

    public String getEmployeeName() {
        return employeeName;
    }

    public String getDesignation() {
        return designation;
    }

    public double getSalary() {
        return salary;
    }

    public String getDepartment() {
        return department;
    }

    public void setSalary(double salary) {
        this.salary = salary;
    }
}