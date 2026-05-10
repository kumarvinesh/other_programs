public class Customer {
    String customerName;
    int customerId;
    int budget;

    public Customer(String customerName, int customerId, int budget){
    this.customerName = customerName;
    this.customerId = customerId;
    this.budget = budget;
    }

    public void setCustomerName(String customerName){
    this.customerName = customerName;
    }

    public void setCustomerId(int customerId){
        this.customerId = customerId;
    }
    public void setBudget(int budget){
    this.budget = budget;
    }

    public String getCustomerName(){
        return customerName;
    }
    public int getCustomerId(){
        return customerId;
    }
    public int getBudget(){
        return budget;
    }
  

    void canBuy(Car2 c){
     
        System.out.println("Customer name: " + getCustomerName());
        System.out.println("Customer Id: " + getCustomerId());
        System.out.println("Customer budget: $" + getBudget());
        System.out.println();
        
     
    }
}
