import java.util.ArrayList;
import java.util.Scanner;

public class Main {

    private static Store store = new Store();
    private static PaymentService paymentService = new PaymentService();
    private static User currentUser;
    private static Scanner scanner = new Scanner(System.in);

    public static void main(String[] args) {
        System.out.println("=== Welcome to the Online Shopping System ===");
        start();
    }

    private static void start() {
        while (true) {
            System.out.println("\n1. Register");
            System.out.println("2. Login");
            System.out.println("3. Exit");
            System.out.print("Choose an option: ");
            String choice = scanner.nextLine();

            if (choice.equals("1")) {
                register();
            } else if (choice.equals("2")) {
                login();
            } else if (choice.equals("3")) {
                System.out.println("Thank you for using the system. Goodbye!");
                break;
            } else {
                System.out.println("Invalid input, try again.");
            }
        }
    }

    private static void register() {
        System.out.print("Enter your name: ");
        String name = scanner.nextLine();
        currentUser = store.registerUser(name);
        System.out.println("Registration successful. Your user ID is: " + currentUser.getId());
        userMenu();
    }

    private static void login() {
        System.out.print("Enter your user ID: ");
        String input = scanner.nextLine();

        try {
            int userId = Integer.parseInt(input);
            User user = store.getUserById(userId);
            if (user != null) {
                currentUser = user;
                System.out.println("Login successful. Welcome " + currentUser.getName() + "!");
                userMenu();
            } else {
                System.out.println("User not found. Please register first.");
            }
        } catch (NumberFormatException e) {
            System.out.println("Invalid user ID format.");
        }
    }

    private static void userMenu() {
        while (true) {
            System.out.println("\nUser Menu - Logged in as: " + currentUser.getName());
            System.out.println("1. View Products");
            System.out.println("2. View Shopping Cart");
            System.out.println("3. Add Product to Cart");
            System.out.println("4. Checkout");
            System.out.println("5. View My Orders");
            System.out.println("6. Logout");
            System.out.print("Choose an option: ");
            String choice = scanner.nextLine();

            if (choice.equals("1")) {
                showProducts();
            } else if (choice.equals("2")) {
                showCart();
            } else if (choice.equals("3")) {
                addProductToCart();
            } else if (choice.equals("4")) {
                checkout();
            } else if (choice.equals("5")) {
                showOrders();
            } else if (choice.equals("6")) {
                currentUser = null;
                System.out.println("Logged out.");
                break;
            } else {
                System.out.println("Invalid input, please try again.");
            }
        }
    }

    private static void showProducts() {
        System.out.println("\nAvailable Products:");
        ArrayList<Product> products = store.getAllProducts();
        for (int i = 0; i < products.size(); i++) {
            System.out.println(products.get(i).toString());
        }
    }

    private static void showCart() {
        System.out.println("\nYour Shopping Cart:");
        ShoppingCart cart = currentUser.getCart();
        if (cart.isEmpty()) {
            System.out.println("Cart is empty.");
            return;
        }
        for (int i = 0; i < cart.getProducts().size(); i++) {
            Product p = cart.getProducts().get(i);
            int qty = cart.getQuantities().get(i);
            System.out.println("- " + p.getName() + " x" + qty + " = $" + String.format("%.2f", p.getPrice() * qty));
        }
        System.out.println("Total: $" + String.format("%.2f", cart.getTotalAmount()));
    }

    private static void addProductToCart() {
        showProducts();
        System.out.print("Enter the product ID to add: ");
        String input = scanner.nextLine();

        try {
            int productId = Integer.parseInt(input);
            Product product = store.getProductById(productId);
            if (product == null) {
                System.out.println("Product not found.");
                return;
            }
            System.out.print("Enter quantity: ");
            int quantity = Integer.parseInt(scanner.nextLine());
            if (quantity <= 0) {
                System.out.println("Quantity must be positive.");
                return;
            }
            if (quantity > product.getQuantityAvailable()) {
                System.out.println("Only " + product.getQuantityAvailable() + " units available.");
                return;
            }
            currentUser.getCart().addProduct(product, quantity);
            System.out.println("Added " + quantity + " x " + product.getName() + " to cart.");
        } catch (NumberFormatException e) {
            System.out.println("Invalid input.");
        }
    }

    private static void checkout() {
        ShoppingCart cart = currentUser.getCart();
        if (cart.isEmpty()) {
            System.out.println("Your cart is empty!");
            return;
        }
        System.out.println("Your total is $" + String.format("%.2f", cart.getTotalAmount()) + ". Proceed to payment? (yes/no)");
        String confirm = scanner.nextLine();
        if (confirm.equalsIgnoreCase("yes")) {
            boolean paymentSuccess = paymentService.processPayment(cart.getTotalAmount());
            if (paymentSuccess) {
                Order order = store.placeOrder(currentUser);
                if (order != null) {
                    System.out.println("Order placed successfully!");
                    System.out.println(order.toString());
                } else {
                    System.out.println("Order failed.");
                }
            } else {
                System.out.println("Payment failed.");
            }
        } else {
            System.out.println("Checkout cancelled.");
        }
    }

    private static void showOrders() {
        ArrayList<Order> orders = store.getOrdersByUser(currentUser);
        if (orders.size() == 0) {
            System.out.println("You have not placed any orders yet.");
            return;
        }
        System.out.println("\nYour Orders:");
        for (int i = 0; i < orders.size(); i++) {
            System.out.println(orders.get(i).toString());
        }
    }

}
