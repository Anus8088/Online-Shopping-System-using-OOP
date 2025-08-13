import java.text.DecimalFormat;

public class Product {
    private int id;
    private String name;
    private double price;
    private int quantityAvailable;

    public Product(int id, String name, double price, int quantityAvailable) {
        this.id = id;
        this.name = name;
        this.price = price;
        this.quantityAvailable = quantityAvailable;
    }

    public int getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public double getPrice() {
        return price;
    }

    public int getQuantityAvailable() {
        return quantityAvailable;
    }

    public void reduceQuantity(int amount) {
        if (amount <= quantityAvailable) {
            quantityAvailable -= amount;
        }
    }

    public String toString() {
        DecimalFormat df = new DecimalFormat("#.00");
        return "ID: " + id + " | " + name + " | Price: $" + df.format(price) + " | Available: " + quantityAvailable;
    }
}
