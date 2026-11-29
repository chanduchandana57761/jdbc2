package StudentAcademicManagement;



public class Student {

    private int id;
    private String name;
    private String department;
    private int age;

    public Student(int id, String name, String department, int age) {
        this.id = id;
        this.name = name;
        this.department = department;
        this.age = age;
    }

    public int getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public String getDepartment() {
        return department;
    }

    public int getAge() {
        return age;
    }

    public void display() {
        System.out.println(id + " | " + name + " | " +
                department + " | " + age);
    }
}
