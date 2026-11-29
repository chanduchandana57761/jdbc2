package VehicleRental;


import java.sql.*;
import java.util.Scanner;

abstract class Vehicle {
    int id;
    String name, type, status;
    double rent;

    Vehicle(int id, String name, String type, double rent, String status) {
        this.id = id;
        this.name = name;
        this.type = type;
        this.rent = rent;
        this.status = status;
    }

    abstract double calculateRent(int days);
}

class Car extends Vehicle {
    Car(int id, String name, double rent, String status) {
        super(id, name, "Car", rent, status);
    }

    double calculateRent(int days) {
        return rent * days;
    }
}

class Bike extends Vehicle {
    Bike(int id, String name, double rent, String status) {
        super(id, name, "Bike", rent, status);
    }

    double calculateRent(int days) {
        return rent * days;
    }
}

class Truck extends Vehicle {
    Truck(int id, String name, double rent, String status) {
        super(id, name, "Truck", rent, status);
    }

    double calculateRent(int days) {
        return rent * days;
    }
}

public class Main {
    public static void main(String[] args) throws Exception {

        Scanner sc = new Scanner(System.in);

        Connection con = DriverManager.getConnection(
            "jdbc:mysql://localhost:3306/VehicleDB",
            "root", "Admin@123");

        while (true) {
            System.out.println("\n1.Add 2.Display 3.Search 4.Rent 5.Calculate 6.Exit");
            int ch = sc.nextInt();

            if (ch == 1) {
                System.out.print("ID: ");
                int id = sc.nextInt();

                System.out.print("Name: ");
                String name = sc.next();

                System.out.print("1.Car 2.Bike 3.Truck: ");
                int t = sc.nextInt();

                System.out.print("Rent: ");
                double rent = sc.nextDouble();

                Vehicle v;

                if (t == 1)
                    v = new Car(id, name, rent, "Available");
                else if (t == 2)
                    v = new Bike(id, name, rent, "Available");
                else
                    v = new Truck(id, name, rent, "Available");

                PreparedStatement ps = con.prepareStatement(
                    "INSERT INTO vehicles VALUES(?,?,?,?,?)");

                ps.setInt(1, v.id);
                ps.setString(2, v.name);
                ps.setString(3, v.type);
                ps.setDouble(4, v.rent);
                ps.setString(5, v.status);

                ps.executeUpdate();
                System.out.println("Vehicle Added");
            }

            else if (ch == 2) {
                Statement st = con.createStatement();
                ResultSet rs = st.executeQuery(
                    "SELECT * FROM vehicles WHERE availability='Available'");

                while (rs.next())
                    System.out.println(rs.getInt(1) + " " +
                        rs.getString(2) + " " + rs.getString(3) +
                        " " + rs.getDouble(4));
            }

            else if (ch == 3) {
                System.out.print("Enter ID: ");
                int id = sc.nextInt();

                PreparedStatement ps = con.prepareStatement(
                    "SELECT * FROM vehicles WHERE vehicleId=?");

                ps.setInt(1, id);
                ResultSet rs = ps.executeQuery();

                if (rs.next())
                    System.out.println(rs.getString(2) + " " +
                        rs.getString(3) + " " + rs.getDouble(4) +
                        " " + rs.getString(5));
                else
                    System.out.println("Not Found");
            }

            else if (ch == 4) {
                System.out.print("Enter ID: ");
                int id = sc.nextInt();

                PreparedStatement ps = con.prepareStatement(
                    "UPDATE vehicles SET availability='Rented' WHERE vehicleId=? AND availability='Available'");

                ps.setInt(1, id);

                if (ps.executeUpdate() > 0)
                    System.out.println("Vehicle Rented");
                else
                    System.out.println("Not Available");
            }

            else if (ch == 5) {
                System.out.print("Enter ID: ");
                int id = sc.nextInt();

                PreparedStatement ps = con.prepareStatement(
                    "SELECT * FROM vehicles WHERE vehicleId=?");

                ps.setInt(1, id);
                ResultSet rs = ps.executeQuery();

                if (rs.next()) {
                    String name = rs.getString(2);
                    String type = rs.getString(3);
                    double rent = rs.getDouble(4);

                    System.out.print("Enter Days: ");
                    int days = sc.nextInt();

                    Vehicle v;

                    if (type.equals("Car"))
                        v = new Car(id, name, rent, "Available");
                    else if (type.equals("Bike"))
                        v = new Bike(id, name, rent, "Available");
                    else
                        v = new Truck(id, name, rent, "Available");

                    System.out.println("Total Rent: " + v.calculateRent(days));
                } else {
                    System.out.println("Not Found");
                }
            }

            else if (ch == 6) {
                con.close();
                sc.close();
                break;
            }

            else
                System.out.println("Invalid Choice");
        }
    }
}

