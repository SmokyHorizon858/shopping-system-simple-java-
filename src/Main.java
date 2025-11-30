public class Main {
    public static void main(String[] args) {
        Product p1 = new Product("iPad", 799);
        Product p2 = new Product("MacBook Air", 1499);

        DiscountProduct p3 = new DiscountProduct("Airpods", 249, 0.8);
        DiscountProduct p4 = new DiscountProduct("Apple Watch", 599, 0.7);

        ShoppingCart cart = new ShoppingCart();

        cart.addProduct(p1);
        cart.addProduct(p2);
        cart.addProduct(p3);
        cart.addProduct(p4);

        cart.showCart();
    }
}