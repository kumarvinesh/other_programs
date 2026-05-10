
import java.util.Scanner;

class Payment1 {

    double amount;

    void processPayment(double amount) {
        this.amount = amount;
    }

    void displayTransactionDetails() {

    }
}

class CreditCard extends Payment1 {

    @Override
    void processPayment(double amount) {
        this.amount = amount;
        System.out.println("Processing credit card payment....");
    }

    @Override
    void displayTransactionDetails() {
        double fees = (2 * this.amount) / 100;
        double f_charges = this.amount + fees;
        System.out.println(
                "Credit card is used for transaction\nTransaction Successfull! Final Amount Paid: $" + f_charges);
    }
}

class PayPal extends Payment1 {

    @Override
    void processPayment(double amount) {
        this.amount = amount;
        System.out.println("Processing PayPal payment....");
    }

    @Override
    void displayTransactionDetails() {
        double fees = (3 * this.amount) / 100;
        double f_charges = this.amount + fees;
        System.out.println("PayPal is used for transaction\nTransaction Successfull! Final Amount Paid: $" + f_charges);
    }
}

class BitCoin extends Payment1 {

    @Override
    void processPayment(double amount) {
        this.amount = amount;
        System.out.println("Processing BitCoin payment....");
    }

    @Override
    void displayTransactionDetails() {
        double fees = (1 * this.amount) / 100;
        double f_charges = fees + this.amount;
        System.out
                .println("BitCoin is used for transaction\nTransaction Successfull! Final Amount Paid: $" + f_charges);
    }
}

public class polyExample7 {

    public static void main(String[] args) {
        Scanner s1 = new Scanner(System.in);

        boolean b = true;
        while (b == true) {
            System.out.print("Choose Payment Method:\n1. Credit Card\n2. PayPal\n3. BitCoin\nEnter choice: ");

            int choice = s1.nextInt();
            if (choice < 1 || choice > 3) {
                System.out.println("Invalid choice. Please enter a valid payment method.");
                continue;
            }

            System.out.print("Enter Amount: ");
            double amount = s1.nextDouble();

            if (amount <= 0) {
                System.out.println("Please enter a valid amount greater than 0.");
                continue;
            }
            Payment1 p1;
            if (choice == 1) {
                p1 = new CreditCard();

            } else if (choice == 2) {
                p1 = new PayPal();

            } else {
                p1 = new BitCoin();

            }
            p1.processPayment(amount);
            p1.displayTransactionDetails();

            System.out.print("Do you want to use again payment method: yes/no? ");
            String paymentOption = s1.next();
            if (paymentOption.equalsIgnoreCase("yes")) {
                continue;
            } else {
                b = false;
                System.out.println("Thankyou for using our payment method\nHave a great day.");
                break;
            }

        }
        s1.close();
    }
}

// import java.util.Scanner;

// class Payment1 {
// double amount;

// void processPayment(double amount) {
// this.amount = amount;
// }

// void displayTransactionDetails() {
// }
// }

// class CreditCard extends Payment1 {
// @Override
// void processPayment(double amount) {
// this.amount = amount;
// System.out.println("Processing credit card payment....");
// }

// @Override
// void displayTransactionDetails() {
// double fees = (2 * this.amount) / 100;
// double f_charges = this.amount + fees;
// System.out.println("Credit card is used for transaction\nTransaction
// Successful! Final Amount Paid: $" + f_charges);
// }
// }

// class PayPal extends Payment1 {
// @Override
// void processPayment(double amount) {
// this.amount = amount;
// System.out.println("Processing PayPal payment....");
// }

// @Override
// void displayTransactionDetails() {
// double fees = (3 * this.amount) / 100;
// double f_charges = this.amount + fees;
// System.out.println("PayPal is used for transaction\nTransaction Successful!
// Final Amount Paid: $" + f_charges);
// }
// }

// class BitCoin extends Payment1 {
// @Override
// void processPayment(double amount) {
// this.amount = amount;
// System.out.println("Processing BitCoin payment....");
// }

// @Override
// void displayTransactionDetails() {
// double fees = (1 * this.amount) / 100;
// double f_charges = fees + this.amount;
// System.out.println("BitCoin is used for transaction\nTransaction Successful!
// Final Amount Paid: $" + f_charges);
// }
// }

// public class polyExample7 {
// public static void main(String[] args) {
// Scanner s1 = new Scanner(System.in);
// boolean b = true;

// while (b) {
// System.out.print("Choose Payment Method:\n1. Credit Card\n2. PayPal\n3.
// BitCoin\nEnter choice: ");
// int choice = s1.nextInt();

// if (choice < 1 || choice > 3) {
// System.out.println("Invalid choice. Please enter a valid payment method.");
// continue;
// }

// System.out.print("Enter Amount: ");
// double amount = s1.nextDouble();

// if (amount <= 0) {
// System.out.println("Please enter a valid amount greater than 0.");
// continue;
// }

// Payment1 p1;
// if (choice == 1) {
// p1 = new CreditCard();
// } else if (choice == 2) {
// p1 = new PayPal();
// } else {
// p1 = new BitCoin();
// }

// p1.processPayment(amount);
// p1.displayTransactionDetails();

// System.out.print("Do you want to use another payment method? (yes/no): ");
// String paymentOption = s1.next();

// if (!paymentOption.equalsIgnoreCase("yes")) {
// b = false;
// System.out.println("Thank you for using our payment system!\nHave a great
// day.");
// }
// }
// s1.close();
// }
// }
