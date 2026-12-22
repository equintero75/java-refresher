package refresher;

public class Order {
    private final String customer;
    private final String drink;
    private final Size size;

    public Order(String customer, String drink, Size size) {
        this.customer = customer;
        this.drink = drink;
        this.size = size;
    }

    public String getCustomer() {
        return customer;
    }

    public boolean isLarge() {
        return size == Size.LARGE;
    }

    @Override
    public String toString() {
        return customer + " ordered a " + size + " " + drink;
    }
}