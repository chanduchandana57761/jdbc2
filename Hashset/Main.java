package Hashset;


import java.sql.*;
import java.util.*;

public class Main {
    public static void main(String[] args) throws Exception {

        Scanner sc = new Scanner(System.in);
        HashSet<String> set = new HashSet<>();

        Connection con = DriverManager.getConnection(
            "jdbc:mysql://localhost:3306/ShopDB",
            "root", "Admin@123");

        while (true) {
            System.out.println("\n1.Display Categories");
            System.out.println("2.Search Category");
            System.out.println("3.Add Category");
            System.out.println("4.Remove Category");
            System.out.println("5.Count Categories");
            System.out.println("6.Exit");

            int ch = sc.nextInt();

            if (ch == 1) {
                set.clear();

                Statement st = con.createStatement();
                ResultSet rs = st.executeQuery("SELECT * FROM products");

                while (rs.next()) {
                    set.add(rs.getString("category"));
                }

                System.out.println("Unique Categories: " + set);
            }

            else if (ch == 2) {
                System.out.print("Enter Category: ");
                String category = sc.next();

                if (set.contains(category))
                    System.out.println("Category Found");
                else
                    System.out.println("Category Not Found");
            }

            else if (ch == 3) {
                System.out.print("Enter Category: ");
                String category = sc.next();

                if (set.add(category))
                    System.out.println("Category Added");
                else
                    System.out.println("Already Exists");
            }

            else if (ch == 4) {
                System.out.print("Enter Category: ");
                String category = sc.next();

                if (set.remove(category))
                    System.out.println("Category Removed");
                else
                    System.out.println("Category Not Found");
            }

            else if (ch == 5) {
                System.out.println("Total Categories: " + set.size());
            }

            else if (ch == 6) {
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
