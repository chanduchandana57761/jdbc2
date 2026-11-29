package ProductManagement;

import java.sql.*;

public class ProductDAO implements ProductOperations {

    public void addProduct(Product p) {

        String sql = "INSERT INTO products VALUES (?, ?, ?, ?, ?)";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, p.getProductId());
            ps.setString(2, p.getProductName());
            ps.setString(3, p.getCategory());
            ps.setDouble(4, p.getPrice());
            ps.setInt(5, p.getStockQuantity());

            ps.executeUpdate();

            System.out.println("Product Added Successfully");

        } catch (Exception e) {
            System.out.println(e.getMessage());
        }
    }

    public void viewProducts() {

        String sql = "SELECT * FROM products";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {

                System.out.println("Product ID: " + rs.getInt("productId"));
                System.out.println("Name: " + rs.getString("productName"));
                System.out.println("Category: " + rs.getString("category"));
                System.out.println("Price: " + rs.getDouble("price"));
                System.out.println("Stock: " + rs.getInt("stockQuantity"));

                System.out.println("-------------------");
            }

        } catch (Exception e) {
            System.out.println(e.getMessage());
        }
    }

    public void searchProduct(int id) {

        String sql = "SELECT * FROM products WHERE productId = ?";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, id);

            try (ResultSet rs = ps.executeQuery()) {

                if (rs.next()) {

                    System.out.println("Product ID: " + rs.getInt("productId"));
                    System.out.println("Name: " + rs.getString("productName"));
                    System.out.println("Category: " + rs.getString("category"));
                    System.out.println("Price: " + rs.getDouble("price"));
                    System.out.println("Stock: " + rs.getInt("stockQuantity"));

                } else {
                    System.out.println("Product Not Found");
                }
            }

        } catch (Exception e) {
            System.out.println(e.getMessage());
        }
    }

    public void updateProduct(Product p) {

        String sql = "UPDATE products SET productName=?, category=?, price=?, stockQuantity=? WHERE productId=?";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, p.getProductName());
            ps.setString(2, p.getCategory());
            ps.setDouble(3, p.getPrice());
            ps.setInt(4, p.getStockQuantity());
            ps.setInt(5, p.getProductId());

            int result = ps.executeUpdate();

            if (result > 0) {
                System.out.println("Product Updated Successfully");
            } else {
                System.out.println("Product Not Found");
            }

        } catch (Exception e) {
            System.out.println(e.getMessage());
        }
    }

    public void deleteProduct(int id) {

        String sql = "DELETE FROM products WHERE productId = ?";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, id);

            int result = ps.executeUpdate();

            if (result > 0) {
                System.out.println("Product Deleted Successfully");
            } else {
                System.out.println("Product Not Found");
            }

        } catch (Exception e) {
            System.out.println(e.getMessage());
        }
    }

    public void viewLowStockProducts() {

        String sql = "SELECT * FROM products WHERE stockQuantity <= 5";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            System.out.println("Low Stock Products:");

            while (rs.next()) {

                System.out.println("ID: " + rs.getInt("productId"));
                System.out.println("Name: " + rs.getString("productName"));
                System.out.println("Stock: " + rs.getInt("stockQuantity"));

                System.out.println("-------------------");
            }

        } catch (Exception e) {
            System.out.println(e.getMessage());
        }
    }
}