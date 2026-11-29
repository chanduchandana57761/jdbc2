package ShoppingManagement;
import java.sql.*;
import java.util.Scanner;

public class OrderDAO {

    Connection con;

    OrderDAO() throws Exception {
        con = DriverManager.getConnection(
            "jdbc:mysql://localhost:3306/shoppingDB",
            "root",
            "Admin@123"
        );
    }

    void addCustomer(Customer c) throws Exception {
        String sql = "INSERT INTO customers VALUES(?,?,?)";
        PreparedStatement ps = con.prepareStatement(sql);

        ps.setInt(1, c.getCustomerId());
        ps.setString(2, c.getCustomerName());
        ps.setString(3, c.getEmail());

        ps.executeUpdate();
        System.out.println("Customer Added Successfully");
    }

    void addProduct(Product p) throws Exception {
        String sql = "INSERT INTO products VALUES(?,?,?)";
        PreparedStatement ps = con.prepareStatement(sql);

        ps.setInt(1, p.getProductId());
        ps.setString(2, p.getProductName());
        ps.setDouble(3, p.getPrice());

        ps.executeUpdate();
        System.out.println("Product Added Successfully");
    }

    void addOrder(Order o) throws Exception {
        String sql = "INSERT INTO orders VALUES(?,?,?,?,?)";
        PreparedStatement ps = con.prepareStatement(sql);

        ps.setInt(1, o.getOrderId());
        ps.setInt(2, o.getCustomer().getCustomerId());
        ps.setInt(3, o.getProduct().getProductId());
        ps.setInt(4, o.getQuantity());
        ps.setDouble(5, o.getTotalAmount());

        ps.executeUpdate();
        System.out.println("Order Placed Successfully");
    }

    void displayOrders() throws Exception {
        String sql = "SELECT c.customerName, p.productName, o.quantity, o.totalAmount " +
                     "FROM orders o " +
                     "JOIN customers c ON o.customerId = c.customerId " +
                     "JOIN products p ON o.productId = p.productId";

        PreparedStatement ps = con.prepareStatement(sql);
        ResultSet rs = ps.executeQuery();

        while (rs.next()) {
            System.out.println("Customer: " + rs.getString("customerName"));
            System.out.println("Product: " + rs.getString("productName"));
            System.out.println("Quantity: " + rs.getInt("quantity"));
            System.out.println("Total Amount: " + rs.getDouble("totalAmount"));
            System.out.println("----------------------");
        }
    }

    public static void main(String[] args) throws Exception {
        OrderDAO dao = new OrderDAO();
        Scanner sc = new Scanner(System.in);

        System.out.println("1. Add Customer");
        System.out.println("2. Add Product");
        System.out.println("3. Place Order");
        System.out.println("4. Display Orders");

        System.out.print("Enter Choice: ");
        int choice = sc.nextInt();
        sc.nextLine();

        switch (choice) {

            case 1:
                System.out.print("Customer ID: ");
                int cid = sc.nextInt();
                sc.nextLine();

                System.out.print("Customer Name: ");
                String cname = sc.nextLine();

                System.out.print("Email: ");
                String email = sc.nextLine();

                dao.addCustomer(new Customer(cid, cname, email));
                break;

            case 2:
                System.out.print("Product ID: ");
                int pid = sc.nextInt();
                sc.nextLine();

                System.out.print("Product Name: ");
                String pname = sc.nextLine();

                System.out.print("Price: ");
                double price = sc.nextDouble();

                dao.addProduct(new Product(pid, pname, price));
                break;

            case 3:
                System.out.print("Order ID: ");
                int oid = sc.nextInt();

                System.out.print("Customer ID: ");
                int customerId = sc.nextInt();

                System.out.print("Product ID: ");
                int productId = sc.nextInt();

                System.out.print("Quantity: ");
                int quantity = sc.nextInt();

                Customer customer = getCustomer(customerId);
                Product product = getProduct(productId);

                if (customer != null && product != null) {
                    Order order = new Order(oid, customer, product, quantity);
                    dao.addOrder(order);
                } else {
                    System.out.println("Customer or Product Not Found");
                }
                break;

            case 4:
                dao.displayOrders();
                break;

            default:
                System.out.println("Invalid Choice");
        }

        dao.con.close();
        sc.close();
    }

    static Customer getCustomer(int id) throws Exception {
        Connection c = DriverManager.getConnection(
            "jdbc:mysql://localhost:3306/shoppingDB", "root", "your_password");

        PreparedStatement ps = c.prepareStatement(
            "SELECT * FROM customers WHERE customerId=?");
        ps.setInt(1, id);

        ResultSet rs = ps.executeQuery();

        Customer customer = null;

        if (rs.next()) {
            customer = new Customer(
                rs.getInt("customerId"),
                rs.getString("customerName"),
                rs.getString("email")
            );
        }

        c.close();
        return customer;
    }

    static Product getProduct(int id) throws Exception {
        Connection c = DriverManager.getConnection(
            "jdbc:mysql://localhost:3306/shoppingDB", "root", "your_password");

        PreparedStatement ps = c.prepareStatement(
            "SELECT * FROM products WHERE productId=?");
        ps.setInt(1, id);

        ResultSet rs = ps.executeQuery();

        Product product = null;

        if (rs.next()) {
            product = new Product(
                rs.getInt("productId"),
                rs.getString("productName"),
                rs.getDouble("price")
            );
        }

        c.close();
        return product;
    }
}
