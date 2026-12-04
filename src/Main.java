import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Scanner;

public class Main {
    private static final Scanner scanner = new Scanner(System.in);
    private static final Map<Integer, Product> catalogue = new LinkedHashMap<>();
    private static final ShoppingCart cart = new ShoppingCart();

    public static void main(String[] args) {
        loadProducts();

        System.out.println("========================================");
        System.out.println("        WELCOME TO ONLINE SHOPPING");
        System.out.println("========================================");

        boolean running = true;
        while (running) {
            showMenu();
            int choice = readInt("Enter your choice: ");

            switch (choice) {
                case 1:
                    showProducts();
                    break;
                case 2:
                    addProduct();
                    break;
                case 3:
                    cart.viewCart();
                    break;
                case 4:
                    updateQuantity();
                    break;
                case 5:
                    removeProduct();
                    break;
                case 6:
                    System.out.printf("Current total: ₹%.2f%n", cart.calculateTotal());
                    break;
                case 7:
                    cart.checkout();
                    break;
                case 0:
                    running = false;
                    System.out.println("Thank you for visiting. Goodbye!");
                    break;
                default:
                    System.out.println("Please select a valid menu option.");
            }
        }

        scanner.close();
    }

    private static void loadProducts() {
        catalogue.put(101, new Product(101, "Wireless Mouse", 499.00));
        catalogue.put(102, new Product(102, "Keyboard", 799.00));
        catalogue.put(103, new Product(103, "Headphones", 1299.00));
        catalogue.put(104, new Product(104, "USB Cable", 199.00));
        catalogue.put(105, new Product(105, "Laptop Stand", 899.00));
    }

    private static void showMenu() {
        System.out.println("\n--------------- MAIN MENU ---------------");
        System.out.println("1. View product catalogue");
        System.out.println("2. Add item to cart");
        System.out.println("3. View shopping cart");
        System.out.println("4. Update item quantity");
        System.out.println("5. Remove item from cart");
        System.out.println("6. Calculate total price");
        System.out.println("7. Checkout");
        System.out.println("0. Exit");
        System.out.println("-----------------------------------------");
    }

    private static void showProducts() {
        System.out.println("\n--------------- PRODUCT CATALOGUE ---------------");
        System.out.printf("%-5s %-22s %10s%n", "ID", "Product", "Price");
        for (Product product : catalogue.values()) {
            System.out.printf("%-5d %-22s ₹%9.2f%n",
                    product.getId(), product.getName(), product.getPrice());
        }
    }

    private static void addProduct() {
        showProducts();
        int id = readInt("Enter product ID to add: ");
        Product product = catalogue.get(id);

        if (product == null) {
            System.out.println("Invalid product ID. Please try again.");
            return;
        }

        int quantity = readInt("Enter quantity: ");
        if (quantity <= 0) {
            System.out.println("Quantity must be greater than zero.");
            return;
        }

        cart.addItem(product, quantity);
    }

    private static void updateQuantity() {
        cart.viewCart();
        if (cart.isEmpty()) {
            return;
        }
        int id = readInt("Enter product ID: ");
        int quantity = readInt("Enter new quantity (0 to remove): ");
        cart.updateQuantity(id, quantity);
    }

    private static void removeProduct() {
        cart.viewCart();
        if (cart.isEmpty()) {
            return;
        }
        int id = readInt("Enter product ID to remove: ");
        cart.removeItem(id);
    }

    private static int readInt(String prompt) {
        while (true) {
            System.out.print(prompt);
            String input = scanner.nextLine().trim();
            try {
                return Integer.parseInt(input);
            } catch (NumberFormatException exception) {
                System.out.println("Please enter a valid whole number.");
            }
        }
    }
}
