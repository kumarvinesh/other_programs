
class Vehicle4{
    String brand = "BMW";
    int speed = 10;

    void displayInfo(){
        System.out.println("Car brand is: " + brand);
        System.out.println("speed of a car: " + speed + "km/h");
    }
}

class Car4 extends Vehicle4{
    String fuelType = "petrol";
    @Override
    void displayInfo(){
        super.displayInfo();
        System.out.println("FuleType: " + fuelType);
    }
    
}

public class oopExercise2 {
    public static void main(String[] args) {
        Car4 c = new Car4();
        c.displayInfo();
    }
}
