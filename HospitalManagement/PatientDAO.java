package HospitalManagement;
import java.sql.*;
import java.util.Scanner;

public class PatientDAO {

    Connection con;

    PatientDAO() throws Exception {
        con = DriverManager.getConnection(
            "jdbc:mysql://localhost:3306/hospitalDB",
            "root",
            "your_password"
        );
    }

    void addPatient(Patient p) throws Exception {
        String sql = "INSERT INTO patients VALUES(?,?,?,?,?,?)";
        PreparedStatement ps = con.prepareStatement(sql);

        ps.setInt(1, p.getPatientId());
        ps.setString(2, p.getName());
        ps.setInt(3, p.getAge());
        ps.setString(4, p.getDisease());
        ps.setString(5, p.getDoctorName());
        ps.setDouble(6, p.getConsultationFee());

        ps.executeUpdate();
        System.out.println("Patient Registered Successfully");
    }

    void displayPatients() throws Exception {
        String sql = "SELECT * FROM patients";
        PreparedStatement ps = con.prepareStatement(sql);
        ResultSet rs = ps.executeQuery();

        while (rs.next()) {
            Patient p = new Patient(
                rs.getInt("patientId"),
                rs.getString("patientName"),
                rs.getInt("age"),
                rs.getString("disease"),
                rs.getString("doctorName"),
                rs.getDouble("consultationFee")
            );

            p.displayDetails();
        }
    }

    void searchPatient(int id) throws Exception {
        String sql = "SELECT * FROM patients WHERE patientId=?";
        PreparedStatement ps = con.prepareStatement(sql);

        ps.setInt(1, id);
        ResultSet rs = ps.executeQuery();

        if (rs.next()) {
            Patient p = new Patient(
                rs.getInt("patientId"),
                rs.getString("patientName"),
                rs.getInt("age"),
                rs.getString("disease"),
                rs.getString("doctorName"),
                rs.getDouble("consultationFee")
            );

            p.displayDetails();
        } else {
            System.out.println("Patient Not Found");
        }
    }

    void updateDoctor(int id, String doctor) throws Exception {
        String sql = "UPDATE patients SET doctorName=? WHERE patientId=?";
        PreparedStatement ps = con.prepareStatement(sql);

        ps.setString(1, doctor);
        ps.setInt(2, id);

        int rows = ps.executeUpdate();

        if (rows > 0)
            System.out.println("Doctor Updated Successfully");
        else
            System.out.println("Patient Not Found");
    }

    void deletePatient(int id) throws Exception {
        String sql = "DELETE FROM patients WHERE patientId=?";
        PreparedStatement ps = con.prepareStatement(sql);

        ps.setInt(1, id);

        int rows = ps.executeUpdate();

        if (rows > 0)
            System.out.println("Patient Deleted Successfully");
        else
            System.out.println("Patient Not Found");
    }

    public static void main(String[] args) throws Exception {
        PatientDAO dao = new PatientDAO();
        Scanner sc = new Scanner(System.in);

        System.out.println("1. Register Patient");
        System.out.println("2. Display Patients");
        System.out.println("3. Search Patient");
        System.out.println("4. Update Doctor");
        System.out.println("5. Delete Patient");

        System.out.print("Enter Choice: ");
        int choice = sc.nextInt();

        switch (choice) {
            case 1:
                System.out.print("Patient ID: ");
                int id = sc.nextInt();
                sc.nextLine();

                System.out.print("Patient Name: ");
                String name = sc.nextLine();

                System.out.print("Age: ");
                int age = sc.nextInt();
                sc.nextLine();

                System.out.print("Disease: ");
                String disease = sc.nextLine();

                System.out.print("Doctor Name: ");
                String doctor = sc.nextLine();

                System.out.print("Consultation Fee: ");
                double fee = sc.nextDouble();

                Patient p = new Patient(id, name, age, disease, doctor, fee);
                dao.addPatient(p);
                break;

            case 2:
                dao.displayPatients();
                break;

            case 3:
                System.out.print("Enter Patient ID: ");
                dao.searchPatient(sc.nextInt());
                break;

            case 4:
                System.out.print("Patient ID: ");
                int pid = sc.nextInt();
                sc.nextLine();

                System.out.print("New Doctor Name: ");
                String newDoctor = sc.nextLine();

                dao.updateDoctor(pid, newDoctor);
                break;

            case 5:
                System.out.print("Patient ID: ");
                dao.deletePatient(sc.nextInt());
                break;

            default:
                System.out.println("Invalid Choice");
        }

       
        sc.close();
    }
}