// // public class inheritanceExample1 {
    
// // }

// // Base class
// class Vehicle {
//     String type;

//     Vehicle(String type) {
//         this.type = type;
//     }

//     void displayType() {
//         System.out.println("Vehicle Type: " + type);
//     }
// }

// // Child class of Vehicle
// class Car extends Vehicle {
//     String brand;

//     // Constructor must match the parameters being passed
//     Car(String type, String brand) {
//         super(type);  // Calls Vehicle's constructor
//         this.brand = brand;
//     }

//     void displayBrand() {
//         System.out.println("Brand: " + brand);
//     }
// }

// // Child class of Car (Grandchild of Vehicle)
// class ElectricCar extends Car {
//     int batteryCapacity;

//     // Constructor calling parent (Car)
//     ElectricCar(String type, String brand, int batteryCapacity) {
//         super(type, brand);  // Calls Car's constructor
//         this.batteryCapacity = batteryCapacity;
//     }

//     void displayDetails() {
//         displayType();
//         displayBrand();
//         System.out.println("Battery Capacity: " + batteryCapacity + " kWh");
//     }
// }

// // Main class to run the program
// public class inheritanceExample1 {
//     public static void main(String[] args) {
//         // Creating an object of ElectricCar
//         ElectricCar tesla = new ElectricCar("Car", "Tesla", 100);

//         // Displaying details
//         tesla.displayDetails();
//     }
// }

// Base class
class Vehicle {
    String type;

    // Constructor
    Vehicle(String type) {
        this.type = type;
    }

    void displayType() {
        System.out.println("Vehicle Type: " + type);
    }
}

// Intermediate class (Child of Vehicle)
class Car extends Vehicle {
    String brand;

    // Constructor with two parameters
    Car(String type, String brand) {
        super(type);  // Calls Vehicle's constructor
        this.brand = brand;
    }

    void displayBrand() {
        System.out.println("Brand: " + brand);
    }
}

// Subclass of Car (Grandchild of Vehicle)
class ElectricCar extends Car {
    int batteryCapacity;

    // Constructor calling Car's constructor
    ElectricCar(String type, String brand, int batteryCapacity) {
        super(type, brand);  // Calls Car's constructor
        this.batteryCapacity = batteryCapacity;
    }

    void displayDetails() {
        displayType();
        displayBrand();
        System.out.println("Battery Capacity: " + batteryCapacity + " kWh");
    }
}

// Main class
public class inheritanceExample1 {
    public static void main(String[] args) {
        // Creating an object of ElectricCar
        ElectricCar tesla = new ElectricCar("Car", "Tesla", 100);

        // Displaying details
        tesla.displayDetails();
    }
}

