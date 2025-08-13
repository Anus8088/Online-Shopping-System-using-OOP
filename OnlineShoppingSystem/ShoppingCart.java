import java.util.ArrayList;

public class ShoppingCart {

    private ArrayList<Product> products;
    private ArrayList<Integer> quantities;

    public ShoppingCart() {
        products = new ArrayList<Product>();
        quantities = new ArrayList<Integer>();
    }

    public void addProduct(Product product, int quantity) {
        int index = products.indexOf(product);
        if (index >= 0) {
            int oldQuantity = quantities.get(index);
            quantities.set(index, oldQuantity + quantity);
        } else {
            products.add(product);
            quantities.add(quantity);
        }
    }

    public void removeProduct(Product product) {
        int index = products.indexOf(product);
        if (index >= 0) {
            products.remove(index);
            quantities.remove(index);
        }
    }

    public ArrayList<Product> getProducts() {
        return products;
    }

    public ArrayList<Integer> getQuantities() {
        return quantities;
    }

    public double getTotalAmount() {
        double total = 0;
        for (int i = 0; i < products.size(); i++) {
            Product p = products.get(i);
            int q = quantities.get(i);
            total += p.getPrice() * q;
        }
        return total;
    }

    public void clearCart() {
        products.clear();
        quantities.clear();
    }

    public boolean isEmpty() {
        return products.size() == 0;
    }
}
