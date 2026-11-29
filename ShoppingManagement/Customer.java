package ShoppingManagement;

public class Customer {
    private int customerId;
    private String customerName;
    private String email;

    public Customer(int id, String name, String email) {
        this.customerId = id;
        this.customerName = name;
        this.email = email;
    }

    public int getCustomerId() {
        return customerId;
    }

    public String getCustomerName() {
        return customerName;
    }

    public String getEmail() {
        return email;
    }

    public void setCustomerName(String name) {
        this.customerName = name;
    }

    public void setEmail(String email) {
        this.email = email;
    }
    public void setCustomerId(int id) {
    this.customerId = id;
}
}
