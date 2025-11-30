public class DiscountProduct extends Product {
    private double discount; //example: 0.8 means 20% off

    public DiscountProduct(String name, double price, double discount) {
        super(name, price);
        this.discount = discount;
    }

    public double getDiscountPrice() {
        return getPrice() * discount;
    }

    @Override
    public String getInfo() {
        return getName() + " - original price $" + getPrice() +
                ", discount price $" + getDiscountPrice();
    }

}

