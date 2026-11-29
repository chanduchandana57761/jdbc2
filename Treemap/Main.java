package Treemap;


import java.sql.*;
import java.util.*;

class Customer {
    int id;
    String name, phone, city;

    Customer(int id, String name, String phone, String city) {
        this.id = id;
        this.name = name;
        this.phone = phone;
        this.city = city;
    }

    public String toString() {
        return id + " " + name + " " + phone + " " + city;
    }
}

public class Main {
    public static void main(String[] args) throws Exception {

        Scanner sc = new Scanner(System.in);
        TreeMap<Integer, Customer> map = new TreeMap<>();

        Connection con = DriverManager.getConnection(
            "jdbc:mysql://localhost:3306/CustomerDB",
            "root", "Admin@123");

        while (true) {
            System.out.println("\n1.Add 2.Display 3.Search");
            System.out.println("4.First Customer 5.Last Customer");
            System.out.println("6.Update Phone 7.Count 8.Exit");

            int ch = sc.nextInt();

            if (ch == 1) {
                System.out.print("Enter ID: ");
                int id = sc.nextInt();

                System.out.print("Enter Name: ");
                String name = sc.next();

                System.out.print("Enter Phone: ");
                String phone = sc.next();

                System.out.print("Enter City: ");
                String city = sc.next();

                PreparedStatement ps = con.prepareStatement(
                    "INSERT INTO customers VALUES(?,?,?,?)");

                ps.setInt(1, id);
                ps.setString(2, name);
                ps.setString(3, phone);
                ps.setString(4, city);

                ps.executeUpdate();

                map.put(id, new Customer(id, name, phone, city));
                System.out.println("Customer Added");
            }

            else if (ch == 2) {
                map.clear();

                Statement st = con.createStatement();
                ResultSet rs = st.executeQuery("SELECT * FROM customers");

                while (rs.next()) {
                    Customer c = new Customer(
                        rs.getInt(1),
                        rs.getString(2),
                        rs.getString(3),
                        rs.getString(4));

                    map.put(c.id, c);
                }

                for (Map.Entry<Integer, Customer> e : map.entrySet())
                    System.out.println(e.getValue());
            }

            else if (ch == 3) {
                System.out.print("Enter ID: ");
                int id = sc.nextInt();

                Customer c = map.get(id);

                if (c != null)
                    System.out.println(c);
                else
                    System.out.println("Customer Not Found");
            }

            else if (ch == 4) {
                if (!map.isEmpty())
                    System.out.println(map.get(map.firstKey()));
                else
                    System.out.println("No Customers");
            }

            else if (ch == 5) {
                if (!map.isEmpty())
                    System.out.println(map.get(map.lastKey()));
                else
                    System.out.println("No Customers");
            }

            else if (ch == 6) {
                System.out.print("Enter ID: ");
                int id = sc.nextInt();

                System.out.print("Enter New Phone: ");
                String phone = sc.next();

                PreparedStatement ps = con.prepareStatement(
                    "UPDATE customers SET phone_number=? WHERE customer_id=?");

                ps.setString(1, phone);
                ps.setInt(2, id);

                if (ps.executeUpdate() > 0) {
                    Customer c = map.get(id);

                    if (c != null)
                        c.phone = phone;

                    System.out.println("Phone Updated");
                } else {
                    System.out.println("Customer Not Found");
                }
            }

            else if (ch == 7) {
                System.out.println("Total Customers: " + map.size());
            }

            else if (ch == 8) {
                con.close();
                sc.close();
                break;
            }

            else {
                System.out.println("Invalid Choice");
            }
        }
    }
}
