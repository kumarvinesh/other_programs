// import java.util.Scanner;

// class BankAccount{
//     double balance = 0.0;
    
//     void deposit(double amount){
//     }
//     void withdraw(double amount){
//     }
//     void displayBalance(){
//     }
// }

// class SavingAccount extends BankAccount{
//     @Override
//     void deposit(double amount){
//         balance+=amount;
//         double interest = (5*amount)/100;
//         balance+=interest;
//         System.out.println("Deposit Amount : " + amount);
//         }
//        @Override
//        void displayBalance(){
//         System.out.println("After applying interest, new balance is :" + balance);
//        }

       
// }

// class CheckingAccount extends BankAccount{
//     @Override
//     void withdraw(double amount){
//         if(balance >= 100){
//         balance-=amount;
//       System.out.println("Withdraw amount : " + amount);
//         }
//         else{
//             System.out.println("Insufficient balance.");
//         }
//     }
//     @Override
//     void displayBalance(){
//         System.out.println("new balance is : " + balance);
//     }
// }


// public class polyExample6 {
//     public static void main(String[] args) {
//         Scanner s = new Scanner(System.in);
//         System.out.print("Choose Account Type:\n1. Savings Account\n2. Checking Account\nEnter choice: ");
//         int choice = s.nextInt();

//         BankAccount b1 = new SavingAccount();
      
//         BankAccount b2 = new CheckingAccount();
        

//         if(choice == 1){
//             b1.deposit(500);
//             b1.displayBalance();
//         }
//         else if(choice == 2){
//             b2.withdraw(200);
//             b2.displayBalance();
//         }

//         s.close();
//     }
// }



import java.util.Scanner;

class BankAccount {
    double balance = 0.0;

    void deposit(double amount) {
        balance += amount;
        System.out.println("Deposited Amount: $" + amount);
    }

    void withdraw(double amount) {
        System.out.println("Withdrawal method should be overridden in subclasses.");
    }

    void displayBalance() {
        System.out.println("Current Balance: $" + balance);
    }
}

class SavingAccount extends BankAccount {
    @Override
    void deposit(double amount) {
        super.deposit(amount);
        double interest = (5 * amount) / 100;
        balance += interest;
        System.out.println("Interest Applied: $" + interest);
    }

    @Override
    void displayBalance() {
        System.out.println("After applying interest, new balance is: $" + balance);
    }
}

class CheckingAccount extends BankAccount {
    @Override
    void withdraw(double amount) {
        if (balance - amount >= 100) {
            balance -= amount;
            System.out.println("Withdrawn Amount: $" + amount);
        } else {
            System.out.println("Insufficient balance! Minimum balance of $100 required.");
        }
    }

    @Override
    void displayBalance() {
        System.out.println("Updated balance: $" + balance);
    }
}

public class polyExample6 {
    public static void main(String[] args) {
        Scanner s = new Scanner(System.in);
        System.out.print("Choose Account Type:\n1. Savings Account\n2. Checking Account\nEnter choice: ");
        int choice = s.nextInt();

        BankAccount account;
        
        if (choice == 1) {
            account = new SavingAccount();
            account.deposit(500);
            account.displayBalance();
        } 
        else if (choice == 2) {
            account = new CheckingAccount();
            
            System.out.print("Do you want to deposit money first? (yes/no): ");
            String depositChoice = s.next();
            
            if (depositChoice.equalsIgnoreCase("yes")) {
                System.out.print("Enter deposit amount: ");
                double amount = s.nextDouble();
                account.deposit(amount);
            }

            System.out.print("Enter withdrawal amount: ");
            double withdrawAmount = s.nextDouble();
            account.withdraw(withdrawAmount);
            
            account.displayBalance();
        } 
        else {
            System.out.println("Invalid choice. Please restart the program.");
        }

        s.close();
    }
}

