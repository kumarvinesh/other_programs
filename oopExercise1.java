class BankAccount4{
    private String accountNo;
    private double balance = 0.0;

    public void setAccountNo(String accNo){
      accountNo = accNo;
    }

    public String getAccountNo(){
        return accountNo;
    }

    public void setBalance(double bal){
      if(bal > 0){
        balance = bal;
      }
      else {
        System.out.println("Error: Balance cannot be negative.");
      }
    }

    public double getBalance(){
        return balance;
    }

    void withdraw(double amount){
      if (balance >= amount) {
          balance-=amount;
          System.out.println("You withdraw: $" + amount);
          System.out.println("Withdraw successful.");
      }
      else{
        System.out.println("Insufficient balance.");
      }
    }
    void deposit(double amount){
      if (amount > 0) {
        balance+=amount;
        System.out.println("You deposit: $" + amount);
        System.out.println("deposit successful");
      }
      else {
        System.out.println("Error: Cannot deposit a negative amount.");
    }
    }
}
public class oopExercise1 {
    public static void main(String[] args) {
        BankAccount4 ba = new BankAccount4();
        ba.setAccountNo("1322651001003125");
        ba.setBalance(-50000.0);
        System.out.println("Your account number:" + ba.getAccountNo());
        ba.withdraw(20000.0);
        System.out.println("your balance after withdraw: $" + ba.getBalance());
        ba.deposit(10000);
        System.out.println("your balance after deposit: $" + ba.getBalance());
       
    }
}
