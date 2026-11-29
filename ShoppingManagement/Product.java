package ShoppingManagement;


public class Product {
    private int productId;
    private String productName;
    private double price;

    public Product(int id, String name, double price) {
        this.productId = id;
        this.productName = name;
        this.price = price;
    }

    public int getProductId() {
        return productId;
    }

    public String getProductName() {
        return productName;
    }

    public double getPrice() {
        return price;
    }

    public void setProductName(String name) {
        this.productName = name;
    }

    public void setPrice(double price) {
        this.price = price;
    }
    public void setProductId(int id) {
    this.productId = id;
}
}