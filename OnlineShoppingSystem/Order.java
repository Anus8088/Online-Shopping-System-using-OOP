import java.text.DecimalFormat;

public class Order {

    private int orderId;
    private User user;
    private ShoppingCart cart;
    private double totalAmount;

    public Order(int orderId, User user, ShoppingCart cart, double totalAmount) {
        this.orderId = orderId;
        this.user = user;
        this.cart = cart;
        this.totalAmount = totalAmount;
    }

    public int getOrderId() {
        return orderId;
    }

    public User getUser() {
        return user;
    }

    public ShoppingCart getCart() {
        return cart;
    }

    public double getTotalAmount() {
        return totalAmount;
    }

    public String toString() {
        DecimalFormat df = new DecimalFormat("#.00");
        StringBuilder sb = new StringBuilder();
        sb.append("Order ID: ").append(orderId).append("\n");
        sb.append("User: ").append(user.getName()).append("\n");
        sb.append("Items:\n");
        for (int i = 0; i < cart.getProducts().size(); i++) {
            Product product = cart.getProducts().get(i);
            int qty = cart.getQuantities().get(i);
            sb.append("- ").append(product.getName())
              .append(" x").append(qty)
              .append(" = $").append(df.format(product.getPrice() * qty))
              .append("\n");
        }
        sb.append("Total Amount: $").append(df.format(totalAmount)).append("\n");
        return sb.toString();
    }

}
