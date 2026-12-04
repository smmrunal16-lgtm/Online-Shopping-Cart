import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;

public class ShoppingCart {
    private final ArrayList<Product> cartItems = new ArrayList<>();
    private final HashMap<Integer, Integer> quantities = new HashMap<>();
    private final HashMap<Integer, Double> prices = new HashMap<>();

    public void addItem(Product product, int quantity) {
        if (product == null || quantity <= 0) {
            System.out.println("Invalid product or quantity.");
            return;
        }

        int id = product.getId();
        if (!quantities.containsKey(id)) {
            cartItems.add(product);
            quantities.put(id, quantity);
            prices.put(id, product.getPrice());
        } else {
            quantities.put(id, quantities.get(id) + quantity);
        }

        System.out.println(product.getName() + " added to your cart.");
    }

    public void updateQuantity(int productId, int newQuantity) {
        if (!quantities.containsKey(productId)) {
            System.out.println("Product not found in your cart.");
            return;
        }

        if (newQuantity <= 0) {
            removeItem(productId);
            return;
        }

        quantities.put(productId, newQuantity);
        System.out.println("Cart quantity updated.");
    }

    public void removeItem(int productId) {
        if (!quantities.containsKey(productId)) {
            System.out.println("Product not found in your cart.");
            return;
        }

        cartItems.removeIf(product -> product.getId() == productId);
        quantities.remove(productId);
        prices.remove(productId);
        System.out.println("Item removed from cart.");
    }

    public void viewCart() {
        if (cartItems.isEmpty()) {
            System.out.println("\nYour shopping cart is empty.");
            return;
        }

        System.out.println("\n================ YOUR SHOPPING CART ================");
        System.out.printf("%-5s %-22s %10s %8s %12s%n",
                "ID", "Product", "Price", "Qty", "Subtotal");
        System.out.println("-----------------------------------------------------");

        for (Product product : cartItems) {
            int id = product.getId();
            int quantity = quantities.get(id);
            double price = prices.get(id);
            System.out.printf("%-5d %-22s ₹%9.2f %8d ₹%11.2f%n",
                    id, product.getName(), price, quantity, price * quantity);
        }

        System.out.println("-----------------------------------------------------");
        System.out.printf("TOTAL: ₹%.2f%n", calculateTotal());
    }

    public double calculateTotal() {
        double total = 0.0;
        for (Map.Entry<Integer, Integer> entry : quantities.entrySet()) {
            int id = entry.getKey();
            total += prices.get(id) * entry.getValue();
        }
        return total;
    }

    public boolean isEmpty() {
        return cartItems.isEmpty();
    }

    public void checkout() {
        if (isEmpty()) {
            System.out.println("Your cart is empty. Add items before checkout.");
            return;
        }

        viewCart();
        System.out.println("\nThank you for shopping with us!");
        cartItems.clear();
        quantities.clear();
        prices.clear();
        System.out.println("Checkout complete. Your cart has been cleared.");
    }
}
