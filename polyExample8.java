
import java.util.*;

class Product {

    String productName;
    double productPrice;
    double f_price = 0;

    void calculateFinalPrice() {
    }
}

class Electronics extends Product {

    Electronics(String productName, double productPrice) {
        this.productName = productName;
        this.productPrice = productPrice;
    }

    @Override
    void calculateFinalPrice() {
        double tax = (15 * this.productPrice) / 100;
        f_price = tax + this.productPrice;
    }

}

class Clothing extends Product {

    Clothing(String productName, double productPrice) {
        this.productName = productName;
        this.productPrice = productPrice;
    }

    @Override
    void calculateFinalPrice() {
        double tax = (10 * this.productPrice) / 100;
        f_price = tax + this.productPrice;

    }
}

class Groceries extends Product {

    Groceries(String productName, double productPrice) {
        this.productName = productName;
        this.productPrice = productPrice;
    }

    @Override
    void calculateFinalPrice() {
        double tax = (5 * this.productPrice) / 100;
        f_price = tax + this.productPrice;
    }
}

public class polyExample8 {

    public static void main(String[] args) {
        double sum = 0.0;
        String productName;
        Scanner shop = new Scanner(System.in);
        Product product = null;

        Set<String> electronics = new HashSet<>(Arrays.asList("laptop","smartphone","headphone"));
        Set<String> clothing = new HashSet<>(Arrays.asList("t-shirt","jeans","jacket"));
        Set<String> groceries = new HashSet<>(Arrays.asList("milk","eggs","bread"));

        boolean b = true;
        while (b) {
            System.out.println("Electronics devices: 15% GST\n1. Laptop\n2. Smartphone\n3. Headphone\nClothing Items: 10% GST\n4. T-Shirt\n5. Jeans\n6. Jacket\nGrocery Items: 5% GST\n7. Milk\n8. Eggs\n9. Bread");

            while (true) {
                System.out.print("Enter Product name: ");
                productName = shop.nextLine().toLowerCase();
                
                if (electronics.contains(productName) || groceries.contains(productName) || clothing.contains(productName)) {
                    break;
                } 
                else {
                    System.out.println("Invalid product! Please choose from the list.");
                }
            }

            System.out.print("Enter price : ");
            double productPrice = shop.nextDouble();

            while (productPrice <= 0) {
                System.out.println("Please enter correct price");
                System.out.print("Enter price : ");
                productPrice = shop.nextDouble();

            }

            if (electronics.contains(productName)) {
                product = new Electronics(productName, productPrice);
            } 
            else if (clothing.contains(productName)) {
                product = new Clothing(productName, productPrice);
            } 
            else if(groceries.contains(productName)) {
                product = new Groceries(productName, productPrice);
            }



            product.calculateFinalPrice();
            sum += product.f_price;
            
            System.out.print("Do you want to buy something else: yes/no? ");
            String choice = shop.next();

            if (!choice.equalsIgnoreCase("yes")) {
                System.out.println("Final bill after GST : $" + sum);
                b = false;
                
            } 
           

        }

        shop.close();
    }
}




