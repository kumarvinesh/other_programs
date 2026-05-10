

// class BankAccount{
//     String accountHolder = "vinesh kumar";
//     double balance = 5000.0;
    
//     void showAccountHolderName(){
//         System.out.println("Account holder: " + accountHolder);
//     }

//     void showInitialBalance(){
//         System.out.println("Initial balance: $" + balance);
//     }

//     void deposit(double amount){
//      this.balance+=amount;
//      System.out.println("Deposit: $" + amount);
//     }

//     void withdraw(double amount){
//      if(amount > this.balance){
//        System.out.println("Sorry! Insufficient balance");
//      }
//      else{
//         this.balance-=amount;
//         System.out.println("withdraw: $" + amount);
//      }
//     }

// }

// class SavingsAccount extends BankAccount{
    
//     double interestRate;
//     void calculateInterest(){
        
//         showAccountHolderName();
//         showInitialBalance();
//         deposit(2000.0);
//         withdraw(1000.0);
//         System.out.println("balance after transaction: $" + this.balance);
//         interestRate = this.balance * 0.05 * 1;
//         System.out.println("Interest Earned: $" + interestRate);
//     }
   
// }

// class FixedDepositAccount extends SavingsAccount{
// int lockInPeriods = 12;
// void applyFixedDeposit(){
//     System.out.println("Fixed Deposit Applied for " + lockInPeriods + " months");
// }
// }




// public class inheritanceExample2 {
//    public static void main(String[] args) {
//     FixedDepositAccount fda = new FixedDepositAccount();
//     fda.calculateInterest();
//     fda.applyFixedDeposit();
//    } 
// }

// class BankAccount {
//     String accountHolder;
//     double balance;
    
//     // Constructor to initialize account details
//     BankAccount(String accountHolder, double balance) {
//         this.accountHolder = accountHolder;
//         this.balance = balance;
//     }

//     void showAccountDetails() {
//         System.out.println("Account Holder: " + accountHolder);
//         System.out.println("Current Balance: $" + balance);
//     }

//     void deposit(double amount) {
//         this.balance += amount;
//         System.out.println("Deposited: $" + amount);
//     }

//     void withdraw(double amount) {
//         if (amount > this.balance) {
//             System.out.println("Sorry! Insufficient balance.");
//         } else {
//             this.balance -= amount;
//             System.out.println("Withdrawn: $" + amount);
//         }
//     }
// }

// // Inherits BankAccount
// class SavingsAccount extends BankAccount {
//     double interestRate;

//     // Constructor using super()
//     SavingsAccount(String accountHolder, double balance, double interestRate) {
//         super(accountHolder, balance);
//         this.interestRate = interestRate;
//     }

//     void calculateInterest() {
//         double interest = this.balance * (interestRate / 100);
//         System.out.println("Interest Earned: $" + interest);
//     }
// }

// // Inherits SavingsAccount
// class FixedDepositAccount extends SavingsAccount {
//     int lockInPeriod;

//     // Constructor using super()
//     FixedDepositAccount(String accountHolder, double balance, double interestRate, int lockInPeriod) {
//         super(accountHolder, balance, interestRate);
//         this.lockInPeriod = lockInPeriod;
//     }

//     void applyFixedDeposit() {
//         System.out.println("Fixed Deposit Applied for " + lockInPeriod + " months.");
//     }
// }

// // Main Class
// public class inheritanceExample2 {
//     public static void main(String[] args) {
//         // Creating a FixedDepositAccount Object
//         FixedDepositAccount fda = new FixedDepositAccount("Vinesh Kumar", 5000.0, 5.0, 12);
        
//         // Display account details
//         fda.showAccountDetails();

//         // Perform transactions
//         fda.deposit(2000.0);
//         fda.withdraw(1000.0);
        
//         // Display balance & interest
//         fda.showAccountDetails();
//         fda.calculateInterest();

//         // Apply Fixed Deposit
//         fda.applyFixedDeposit();
//     }
// }

import java.util.ArrayList;
import java.util.List;

class BankAccount {
    String accountHolder;
    double balance;
    List<String> transactionHistory = new ArrayList<>(); // List to store transactions

    BankAccount(String accountHolder, double balance) {
        this.accountHolder = accountHolder;
        this.balance = balance;
    }

    void showAccountDetails() {
        System.out.println("\nAccount Holder: " + accountHolder);
        System.out.println("Current Balance: $" + balance);
    }

    void deposit(double amount) {
        this.balance += amount;
        transactionHistory.add("Deposited: $" + amount);
        System.out.println("Deposited: $" + amount);
    }

    void withdraw(double amount) {
        if (amount > this.balance) {
            System.out.println("Sorry! Insufficient balance.");
            transactionHistory.add("Failed Withdrawal Attempt: $" + amount + " (Insufficient Balance)");
        } else {
            this.balance -= amount;
            transactionHistory.add("Withdrawn: $" + amount);
            System.out.println("Withdrawn: $" + amount);
        }
    }

    void showTransactionHistory() {
        System.out.println("\nTransaction History for " + accountHolder + ":");
        for (String transaction : transactionHistory) {
            System.out.println(transaction);
        }
    }
}

// Savings Account inherits from BankAccount
class SavingsAccount extends BankAccount {
    double interestRate;

    SavingsAccount(String accountHolder, double balance, double interestRate) {
        super(accountHolder, balance);
        this.interestRate = interestRate;
    }

    void calculateInterest() {
        double interest = this.balance * (interestRate / 100);
        transactionHistory.add("Interest Earned: $" + interest);
        System.out.println("Interest Earned: $" + interest);
    }
}

// Current Account (Hierarchical Inheritance)
class CurrentAccount extends BankAccount {
    double overdraftLimit;

    CurrentAccount(String accountHolder, double balance, double overdraftLimit) {
        super(accountHolder, balance);
        this.overdraftLimit = overdraftLimit;
    }

    void useOverdraft(double amount) {
        if (amount <= overdraftLimit) {
            balance -= amount;
            transactionHistory.add("Overdraft Used: $" + amount);
            System.out.println("Overdraft used: $" + amount);
        } else {
            System.out.println("Overdraft limit exceeded!");
            transactionHistory.add("Overdraft Attempt Failed: $" + amount + " (Limit Exceeded)");
        }
    }
}

// Main Class
public class inheritanceExample2 {
    public static void main(String[] args) {
        // Savings Account
        SavingsAccount sa = new SavingsAccount("Vinesh Kumar", 5000.0, 5.0);
        sa.showAccountDetails();
        sa.deposit(2000.0);
        sa.withdraw(1000.0);
        sa.calculateInterest();
        sa.showTransactionHistory(); // Display transaction history

        // Current Account
        CurrentAccount ca = new CurrentAccount("Rahul Sharma", 3000.0, 1000.0);
        ca.showAccountDetails();
        ca.useOverdraft(800.0);
        ca.withdraw(500.0);
        ca.deposit(2000.0);
        ca.showTransactionHistory(); // Display transaction history
    }
}

