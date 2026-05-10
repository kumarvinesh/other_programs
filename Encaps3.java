import java.util.ArrayList;
import java.util.Scanner;

class Product2 {
    private String name;
    private double price;
    private int stockQuantity;

    public Product2(String name, double price, int stockQuantity) {
        this.name = name;
        this.price = price;
        this.stockQuantity = stockQuantity;
    }

    public String getName() {
        return name;
    }

    public double getPrice() {
        return price;
    }

    public int getStockQuantity() {
        return stockQuantity;
    }

    public void reduceStock(int quantity) {
        if (quantity <= stockQuantity) {
            stockQuantity -= quantity;
        }
    }
}

class CartItem {
    private Product2 product;
    private int quantity;

    public CartItem(Product2 product, int quantity) {
        this.product = product;
        this.quantity = quantity;
    }

    public Product2 getProduct() {
        return product;
    }

    public int getQuantity() {
        return quantity;
    }
}

class ShoppingCart {
    private ArrayList<CartItem> cartItems = new ArrayList<>();

    public void addProduct(Product2 product, int quantity) {
        if (product.getStockQuantity() >= quantity) {
            cartItems.add(new CartItem(product, quantity));
            product.reduceStock(quantity);
            System.out.println(quantity + " " + product.getName() + "(s) added to cart.");
        } else {
            System.out.println("Not enough stock available.");
        }
    }

    public void viewCart() {
        if (cartItems.isEmpty()) {
            System.out.println("Your cart is empty.");
        } else {
            System.out.println("Your Cart:");
            for (CartItem item : cartItems) {
                System.out.println(item.getProduct().getName() + " - Quantity: " + item.getQuantity());
            }
        }
    }
}

public class Encaps3 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        ShoppingCart cart = new ShoppingCart();

        ArrayList<Product2> store = new ArrayList<>();
        store.add(new Product2("Laptop", 1000.0, 5));
        store.add(new Product2("Phone", 500.0, 10));
        store.add(new Product2("Headphones", 100.0, 15));

        while (true) {
            System.out.println("\nMenu:");
            System.out.println("1. View Store");
            System.out.println("2. View Cart");
            System.out.println("3. Exit");
            System.out.print("Enter your choice: ");
            int choice = scanner.nextInt();
            scanner.nextLine(); 

            if (choice == 1) {
                System.out.println("\nAvailable Products:");
                for (Product2 product : store) {
                    System.out.println(product.getName() + " - Price: $" + product.getPrice() + " - Stock: " + product.getStockQuantity());
                }
                
                System.out.print("Do you want to buy something? (yes/no): ");
                String buyChoice = scanner.nextLine();
                if (buyChoice.equalsIgnoreCase("yes")) {
                    System.out.print("Enter product name: ");
                    String productName = scanner.nextLine();
                    
                    Product2 selectedProduct = null;
                    for (Product2 product : store) {
                        if (product.getName().equalsIgnoreCase(productName)) {
                            selectedProduct = product;
                            break;
                        }
                    }
                    
                    if (selectedProduct != null) {
                        System.out.print("Enter quantity: ");
                        int quantity = scanner.nextInt();
                        cart.addProduct(selectedProduct, quantity);
                    } else {
                        System.out.println("Product not found.");
                    }
                }
            } else if (choice == 2) {
                cart.viewCart();
            } else if (choice == 3) {
                System.out.println("Exiting the shopping app. Thank you!");
                break;
            } else {
                System.out.println("Invalid choice. Try again.");
            }
        }
        scanner.close();
    }
}
