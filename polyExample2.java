// Parent class
class Employee {
    void salaryCalculated() {
        System.out.println("Salary calculated");
    }
}

// Full-Time Employee Class
class FullTimeEmployee extends Employee {
    double salary;

    FullTimeEmployee(double salary) {
        this.salary = salary;
    }

    @Override
    void salaryCalculated() {
        System.out.println("Salary of full-time employee is: " + salary);
    }
}

// Part-Time Employee Class
class PartTimeEmployee extends Employee {
    int wagesPerHour;
    int numOfHours;

    PartTimeEmployee(int wagesPerHour, int numOfHours) {
        this.wagesPerHour = wagesPerHour;
        this.numOfHours = numOfHours;
    }

    @Override
    void salaryCalculated() {
        double monthlySalary = wagesPerHour * numOfHours * 30;
        System.out.println("Salary of part-time job employee is: " + monthlySalary);
    }
}

// Main class
public class polyExample2 {
    public static void main(String[] args) {
        // Creating an array of Employee objects (max 5 employees)
        Employee[] employees = new Employee[10];

        // Adding employees to the array
        employees[0] = new FullTimeEmployee(50000);
        employees[1] = new PartTimeEmployee(11, 5);
        employees[2] = new FullTimeEmployee(60000);
        employees[3] = new PartTimeEmployee(15, 6);
        employees[4] = new FullTimeEmployee(45000);
        employees[5] = new FullTimeEmployee(30000);
        employees[6] = new PartTimeEmployee(6, 3);
        employees[7] = new FullTimeEmployee(70000);
        employees[8] = new PartTimeEmployee(10, 6);
        employees[9] = new FullTimeEmployee(45000);

        // Loop through the array and calculate salaries
        for (Employee emp : employees) {
            emp.salaryCalculated();
        }
    }
}
