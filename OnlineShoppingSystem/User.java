public class User {
    private int id;
    private String name;
    private ShoppingCart cart;

    public User(int id, String name) {
        this.id = id;
        this.name = name;
        this.cart = new ShoppingCart();
    }

    public int getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public ShoppingCart getCart() {
        return cart;
    }

    public String toString() {
        return "User [id=" + id + ", name=" + name + "]";
    }
}
