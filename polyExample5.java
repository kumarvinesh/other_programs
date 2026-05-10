

class Employee1 {
    void calculateBonus(){
        System.out.println("Bonus calculated.");
    }
}

class Manager extends Employee1{
    int bonus;

    Manager(int bonus){
     this.bonus = bonus;
    }
    @Override
    void calculateBonus(){
        System.out.println("Manager gets a bonus of $" + bonus);
    }
}

class Developer extends Employee1{
    int bonus;
    
    Developer(int bonus){
     this.bonus = bonus;
    }
    @Override
    void calculateBonus(){
        System.out.println("Developer gets a bonus of $" + bonus);
    }
}

class Intern extends Employee1{
    int bonus;
    
    Intern(int bonus){
     this.bonus = bonus;
    }
    @Override
    void calculateBonus(){
        System.out.println("Intern gets a bonus of $" + bonus);
    }
}



public class polyExample5 {
    public static void main(String[] args) {
        Employee1[] employees = {new Manager(5000), new Developer(3000),new Intern(1000)};

        for (Employee1 e : employees) {
            e.calculateBonus();
        }
    }
}
