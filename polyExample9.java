
import java.util.Scanner;

class Employee2{
    int salary;
    int f_salary = 0;
    
    void calculateSalary(Scanner s){

    }
    
}

class Manager1 extends Employee2{
    Manager1(int salary){
      this.salary = salary;
    }
    

    @Override
    void calculateSalary(Scanner s) {
        System.out.print("\nPerformance Ratings: \n1. Excellent- 20% bonus\n2. Good- 15% bonus\n3. Average- 10% bonus\n4. Poor- 5% bonus\nEnter rating: ");
        String exce = s.next();

        int bonusPercentage = switch (exce.toLowerCase()) {
            case "excellent" -> 20;
            case "good" -> 15;
            case "average" -> 10;
            case "poor" -> 5;
            default -> {
                System.out.println("Invalid rating! No bonus applied.");
                yield 0;
            }
        };

        f_salary = (bonusPercentage * this.salary) / 100 + this.salary;
        System.out.println("Salary of Manager including bonus: $" + f_salary);
    }
}

class Developer1 extends Employee2{
      Developer1(int salary){
      this.salary = salary;
    }
    @Override
    void calculateSalary(Scanner s){
    System.out.print("Enter over Time hours : ");
    int overTimeHours = s.nextInt();
    int payPerHour = 200;
    f_salary = (payPerHour * overTimeHours) + this.salary;
    System.out.println("Over Time rate per hour : $" + payPerHour);
    System.out.println("Total salary of Developer : $" + f_salary);
    }
    
}


public class polyExample9 {
    
    public static void main(String[] args) {
        int salary;
        Scanner dev = new Scanner(System.in);
        Employee2 emp2 = null;
        System.out.print("1. Manager\n2. Developer\nEnter employee type : ");
        String choice = dev.next();
        
        System.out.print("Enter base salary : ");
        salary = dev.nextInt();

        
        if(choice.equalsIgnoreCase("manager")){
            emp2 = new Manager1(salary);
           
        }
        else if (choice.equalsIgnoreCase("developer")) {
            emp2 = new Developer1(salary);
        }

        else {
            System.out.println("Invalid employee type! Exiting...");
            dev.close();
            return;
        }
        
        if (emp2 instanceof Manager1) {
            System.out.print("Do you want to give ratings to the Manager yes/no? : ");
            String rate = dev.next();

            if (!rate.equalsIgnoreCase("yes")) {
                System.out.println("Salary of Manager: $" + salary);
            } else {
                emp2.calculateSalary(dev);
            }
        } else {
            emp2.calculateSalary(dev);  
        }


        dev.close();
    }
}
