package Collection;


import java.sql.*;
import java.util.*;

class Order {
    int orderId;
    String customerName;
    String productName;
    double totalAmount;
    String orderStatus;

    Order(int id, String name, String product, double amount, String status) {
        orderId = id;
        customerName = name;
        productName = product;
        totalAmount = amount;
        orderStatus = status;
    }

    void display() {
        System.out.println(orderId + " | " + customerName + " | " +
            productName + " | " + totalAmount + " | " + orderStatus);
    }
}

public class Main {

    public static void main(String[] args) throws Exception {

        String url = "jdbc:mysql://localhost:3306/order_db";
        String user = "root";
        String password = "YOUR_PASSWORD";

        Connection con = DriverManager.getConnection(url, user, password);

        LinkedHashMap<Integer, Order> orders = new LinkedHashMap<>();
        LinkedList<Order> pendingOrders = new LinkedList<>();

        String sql = "SELECT * FROM orders";
        PreparedStatement ps = con.prepareStatement(sql);
        ResultSet rs = ps.executeQuery();

        while (rs.next()) {
            Order o = new Order(
                rs.getInt("order_id"),
                rs.getString("customer_name"),
                rs.getString("product_name"),
                rs.getDouble("total_amount"),
                rs.getString("order_status")
            );

            orders.put(o.orderId, o);

            if (o.orderStatus.equalsIgnoreCase("Pending")) {
                pendingOrders.add(o);
            }
        }

        System.out.println("ALL ORDERS");

        for (Order o : orders.values()) {
            o.display();
        }

        System.out.println("\nPENDING ORDERS");

        for (Order o : pendingOrders) {
            o.display();
        }

        if (!pendingOrders.isEmpty()) {

            Order o = pendingOrders.removeFirst();

            String update = "UPDATE orders SET order_status=? WHERE order_id=?";
            PreparedStatement ps2 = con.prepareStatement(update);

            ps2.setString(1, "Processed");
            ps2.setInt(2, o.orderId);

            ps2.executeUpdate();

            o.orderStatus = "Processed";

            System.out.println("\nPROCESSED ORDER");
            o.display();
        }

        System.out.println("\nREMAINING PENDING ORDERS");

        for (Order o : pendingOrders) {
            o.display();
        }

        System.out.println("\nUPDATED ALL ORDERS");

        for (Order o : orders.values()) {
            o.display();
        }

        con.close();
    }
}

