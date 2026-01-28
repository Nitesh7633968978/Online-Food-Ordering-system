import java.util.*;

class FoodItem {
    int id;
    String name;
    double price;

    FoodItem(int id, String name, double price) {
        this.id = id;
        this.name = name;
        this.price = price;
    }
}

public class OnlineFoodOrderingSystem {

    static Scanner sc = new Scanner(System.in);
    static List<FoodItem> menu = new ArrayList<>();
    static Map<FoodItem, Integer> cart = new HashMap<>();

    public static void main(String[] args) {

        // Menu items
        menu.add(new FoodItem(1, "Pizza", 199));
        menu.add(new FoodItem(2, "Burger", 99));
        menu.add(new FoodItem(3, "Pasta", 149));
        menu.add(new FoodItem(4, "Sandwich", 79));
        menu.add(new FoodItem(5, "Cold Drink", 49));

        int choice;
        do {
            System.out.println("\n===== ONLINE FOOD ORDERING SYSTEM =====");
            System.out.println("1. View Menu");
            System.out.println("2. Add Item to Cart");
            System.out.println("3. Remove Item from Cart");
            System.out.println("4. View Cart");
            System.out.println("5. Place Order");
            System.out.println("6. Exit");
            System.out.print("Enter choice: ");

            choice = sc.nextInt();

            switch (choice) {
                case 1:
                    viewMenu();
                    break;
                case 2:
                    addToCart();
                    break;
                case 3:
                    removeFromCart();
                    break;
                case 4:
                    viewCart();
                    break;
                case 5:
                    placeOrder();
                    break;
                case 6:
                    System.out.println("Thank you for using our service 😊");
                    break;
                default:
                    System.out.println("Invalid choice!");
            }
        } while (choice != 6);
    }

    // View Menu
    static void viewMenu() {
        System.out.println("\n--- FOOD MENU ---");
        for (FoodItem item : menu) {
            System.out.println(item.id + ". " + item.name + " - ₹" + item.price);
        }
    }

    // Add Item to Cart
    static void addToCart() {
        viewMenu();
        System.out.print("Enter item ID to add: ");
        int id = sc.nextInt();

        FoodItem selectedItem = null;
        for (FoodItem item : menu) {
            if (item.id == id) {
                selectedItem = item;
                break;
            }
        }

        if (selectedItem != null) {
            System.out.print("Enter quantity: ");
            int qty = sc.nextInt();
            cart.put(selectedItem, cart.getOrDefault(selectedItem, 0) + qty);
            System.out.println("Item added to cart!");
        } else {
            System.out.println("Invalid item ID!");
        }
    }

    // Remove Item from Cart
    static void removeFromCart() {
        if (cart.isEmpty()) {
            System.out.println("Cart is empty!");
            return;
        }

        viewCart();
        System.out.print("Enter item ID to remove: ");
        int id = sc.nextInt();

        FoodItem itemToRemove = null;
        for (FoodItem item : cart.keySet()) {
            if (item.id == id) {
                itemToRemove = item;
                break;
            }
        }

        if (itemToRemove != null) {
            cart.remove(itemToRemove);
            System.out.println("Item removed from cart.");
        } else {
            System.out.println("Item not found in cart!");
        }
    }

    // View Cart
    static void viewCart() {
        if (cart.isEmpty()) {
            System.out.println("Your cart is empty!");
            return;
        }

        System.out.println("\n--- YOUR CART ---");
        double total = 0;
        for (Map.Entry<FoodItem, Integer> entry : cart.entrySet()) {
            FoodItem item = entry.getKey();
            int qty = entry.getValue();
            double cost = item.price * qty;
            total += cost;
            System.out.println(item.id + ". " + item.name + " x " + qty + " = ₹" + cost);
        }
        System.out.println("Total Amount: ₹" + total);
    }

    // Place Order
    static void placeOrder() {
        if (cart.isEmpty()) {
            System.out.println("Cart is empty! Add items first.");
            return;
        }

        viewCart();
        System.out.println("\nOrder placed successfully 🎉");
        System.out.println("Your food will be delivered soon 🚚");
        cart.clear();
    }
}
