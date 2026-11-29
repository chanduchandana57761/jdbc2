package ProductManagement;

public class Main {

    public static void main(String[] args) {

        ProductDAO dao = new ProductDAO();

        Product p1 = new Product(
            101, "Laptop", "Electronics", 50000, 10
        );

        Product p2 = new Product(
            102, "Mouse", "Accessories", 500, 3
        );

        Product p3 = new Product(
            103, "Keyboard", "Accessories", 1000, 5
        );

        System.out.println("Adding Products:");

        dao.addProduct(p1);
        dao.addProduct(p2);
        dao.addProduct(p3);

        System.out.println("\nAll Products:");

        dao.viewProducts();

        System.out.println("\nSearching Product:");

        dao.searchProduct(101);

        System.out.println("\nUpdating Product:");

        Product p4 = new Product(
            101, "Dell Laptop", "Electronics", 55000, 15
        );

        dao.updateProduct(p4);

        System.out.println("\nLow Stock Products:");

        dao.viewLowStockProducts();

        System.out.println("\nDeleting Product:");

        dao.deleteProduct(103);

        System.out.println("\nFinal Product Details:");

        dao.viewProducts();
    }
}