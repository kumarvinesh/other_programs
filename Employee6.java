public class Employee6 {
    String empName;
    int empId;
    String empPosition;

    public Employee6(String empName, int empId, String empPosition){
    this.empName = empName;
    this.empId = empId;
    this.empPosition = empPosition;
    }

    public void setEmpName(String empName){
        this.empName = empName;
    }
    public void setEmpId(int empId){
    this.empId = empId;
    }
    public void setEmpPosition(String empPosition){
        this.empPosition = empPosition;
    }

    public String getEmpName(){
        return empName;
    }
    public int getEmpId(){
        return empId;
    }
    public String getEmpPosition(){
        return empPosition;
    }
    void sellCar(Car2 c, Customer cust){
     System.out.println("Employee name: " + getEmpName());
     System.out.println("Employee Id: " + getEmpId());
     System.out.println("Employee position: " + getEmpPosition());
     if(cust.getBudget() >= c.getCarPrice()){
     System.out.println(c.getCarName() + " purchased by " + cust.getCustomerName());
     System.out.println("Transaction handled by: " + getEmpName());
     }
     else{
        System.out.println("customer " + cust.getCustomerName() + " does not have budget to buy " + c.getCarName());
     }
     System.out.println();
    }
}
