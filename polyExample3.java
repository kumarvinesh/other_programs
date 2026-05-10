class Vehicle{
    void move(){
        
    }
}

class Car extends Vehicle{
    @Override
    void move(){
        System.out.println("Car is moving on the road.");
    }
}

class Bicycle extends Vehicle{
    @Override
    void move(){
        System.out.println("Bicycle is moving on the track.");
    }
}

class Boat  extends Vehicle{
    @Override
    void move(){
        System.out.println("Boat is sailing in the water.");
    }
}



public class polyExample3{
    public static void main(String[] args) {

        Vehicle[] vehicles = { new Car(), new Bicycle(), new Boat()};

       for (Vehicle v : vehicles) {
        v.move();
       }

        // Vehicle v1 = new Car();
        // v1.move();
        // Vehicle v2 = new Bicycle();
        // v2.move();
        // Vehicle v3 = new Boat();
        // v3.move();
    }
}