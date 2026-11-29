package ShoppingManagement;

public class Order {
    private int orderId;
    private Customer customer;
    private Product product;
    private int quantity;

    public Order(int id, Customer customer, Product product, int quantity) {
        this.orderId = id;
        this.customer = customer;
        this.product = product;
        this.quantity = quantity;
    }

    public int getOrderId() {
        return orderId;
    }

    public Customer getCustomer() {
        return customer;
    }

    public Product getProduct() {
        return product;
    }

    public int getQuantity() {
        return quantity;
    }

    public double getTotalAmount() {
        return product.getPrice() * quantity;
    }

    public void setOrderId(int id) {
    this.orderId = id;
}

public void setCustomer(Customer customer) {
    this.customer = customer;
}

public void setProduct(Product product) {
    this.product = product;
}

public void setQuantity(int quantity) {
    this.quantity = quantity;
}
}
