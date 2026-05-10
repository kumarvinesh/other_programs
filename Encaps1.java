class BankAccount2{
    private String accountHolder;
    private String accountNumber;
    private double balance = 0.0;

    public String getaccountHolderName(){
        return accountHolder;
    }

    public void setaccountHolderName(String accountHolder){
        this.accountHolder = accountHolder;
    }

    public String getaccountHolderNumber(){
        return accountNumber;
    }

    public void setaccountHolderNumber(String accountNumber){
        this.accountNumber = accountNumber;
    }

    void deposit(double amount){
    balance+=amount;
    System.out.println("deposited amount: $" + amount);
    }

    void withdraw(double amount){
    if (amount > balance){
        System.out.println("Insufficient balance.");
    }
    else{
        balance-=amount;
        System.out.println("withdraw amount: $" + amount);
    }
    }

    void showBalance(){
        System.out.println("final balance: $" + balance);
    }

    
}

public class Encaps1 {
    public static void main(String[] args) {
        BankAccount2 b1 = new BankAccount2();

        b1.setaccountHolderName("Vinesh kumar");
        b1.setaccountHolderNumber("1322651001003125");

        System.out.println("Account details:");

        System.out.println("Account holder's name: " + b1.getaccountHolderName());
        System.out.println("Account number: " + b1.getaccountHolderNumber());

        b1.deposit(5000);
        b1.withdraw(2000);
        b1.showBalance();
    }
}
