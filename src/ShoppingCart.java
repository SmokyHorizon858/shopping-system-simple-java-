import java.util.ArrayList;

public class ShoppingCart {
    private ArrayList<Product> items = new ArrayList<>();

    public void addProduct(Product p) {
        items.add(p);
    }

    public void showCart() {
        System.out.println("Shopping cart info: ");

        for (Product p : items) {
            //polymorphism: whatever p is Product or DiscountProduct
            System.out.println("- " + p.getInfo());
        }
    }
}