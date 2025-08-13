import java.util.ArrayList;

public class Store {

    private ArrayList<Product> products;
    private ArrayList<User> users;
    private ArrayList<Order> orders;

    private int nextUserId;
    private int nextOrderId;

    public Store() {
        products = new ArrayList<Product>();
        users = new ArrayList<User>();
        orders = new ArrayList<Order>();
        nextUserId = 1;
        nextOrderId = 1;
        seedProducts();
    }

    private void seedProducts() {
        addProduct(new Product(1, "Laptop", 800.00, 10));
        addProduct(new Product(2, "Smartphone", 600.00, 15));
        addProduct(new Product(3, "Headphones", 150.00, 50));
        addProduct(new Product(4, "Keyboard", 30.00, 40));
        addProduct(new Product(5, "Mouse", 25.00, 45));
    }

    public void addProduct(Product product) {
        products.add(product);
    }

    public ArrayList<Product> getAllProducts() {
        return products;
    }

    public Product getProductById(int id) {
        for (int i = 0; i < products.size(); i++) {
            if (products.get(i).getId() == id) {
                return products.get(i);
            }
        }
        return null;
    }

    public User registerUser(String name) {
        User user = new User(nextUserId, name);
        nextUserId++;
        users.add(user);
        return user;
    }

    public User getUserById(int id) {
        for (int i = 0; i < users.size(); i++) {
            if (users.get(i).getId() == id) {
                return users.get(i);
            }
        }
        return null;
    }

    public Order placeOrder(User user) {
        ShoppingCart cart = user.getCart();
        if (cart.isEmpty()) {
            System.out.println("Your cart is empty. Cannot place an order.");
            return null;
        }

        // Check quantity availability
        for (int i = 0; i < cart.getProducts().size(); i++) {
            Product p = cart.getProducts().get(i);
            int qty = cart.getQuantities().get(i);
            if (p.getQuantityAvailable() < qty) {
                System.out.println("Not enough stock for product: " + p.getName());
                return null;
            }
        }

        // Reduce product quantity
        for (int i = 0; i < cart.getProducts().size(); i++) {
            Product p = cart.getProducts().get(i);
            int qty = cart.getQuantities().get(i);
            p.reduceQuantity(qty);
        }

        double totalAmount = cart.getTotalAmount();
        // Make copy of cart for order
        ShoppingCart orderCart = new ShoppingCart();
        for (int i = 0; i < cart.getProducts().size(); i++) {
            orderCart.addProduct(cart.getProducts().get(i), cart.getQuantities().get(i));
        }
        Order order = new Order(nextOrderId, user, orderCart, totalAmount);
        nextOrderId++;
        orders.add(order);
        cart.clearCart();

        return order;
    }

    public ArrayList<Order> getOrdersByUser(User user) {
        ArrayList<Order> result = new ArrayList<Order>();
        for (int i = 0; i < orders.size(); i++) {
            if (orders.get(i).getUser().getId() == user.getId()) {
                result.add(orders.get(i));
            }
        }
        return result;
    }
}
