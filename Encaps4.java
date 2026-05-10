class Employee5{
  private String EmpName;
  private int EmpID;
  private float salary;

  Employee5(String EmpName, int EmpID, float salary){
   this.EmpName = EmpName;
   this.EmpID = EmpID;
   this.salary = salary;
  }

 public void setEmpName(String EmpName){
     this.EmpName = EmpName;
 }

 public void setEmpID(int EmpID){
 this.EmpID = EmpID;
 }

 public void setEmpSalary(float salary){
 this.salary = salary;
 }

  public String getEmpName(){
    return EmpName;
  }

  public float getEmpSalary(){
    return salary;
  }

  public int getEmpID(){
    return EmpID;
  }

  void printDetails(){
    System.out.println("Employee name: " + getEmpName());
    System.out.println("Employee ID: " + getEmpID());
    System.out.println("Employee Salary: " + getEmpSalary());
  }
}

public class Encaps4 {
    public static void main(String[] args) {
        Employee5 emp = new Employee5("Vinesh Kumar", 1, 50000f);
        emp.setEmpName("kumar");
        emp.setEmpID(2);
        emp.setEmpSalary(60000f);
        emp.printDetails();
    }
}
