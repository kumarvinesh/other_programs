import java.util.Scanner;
import java.util.ArrayList;
import java.util.Iterator;
class Car6{
    int carId;
    String carName;
    int carModel;
    int carPrice;

    public Car6(int carId, String carName, int carModel, int carPrice){
    this.carId = carId;
    this.carName = carName;
    this.carModel = carModel;
    this.carPrice = carPrice;
    }

    public int getCarId(){
        return carId;
    }
    public void setCarName(String carName){
        this.carName = carName;
    }
    public void setCarModel(int carModel){
    this.carModel = carModel;
    }
    public void setCarId(int carId){
        this.carId = carId;
    }
    public void setCarPrice(int carPrice){
        this.carPrice = carPrice;
    }
    void displayCarDetails(){
        System.out.println("Car ID: " + carId);
        System.out.println("Car name: " + carName);
        System.out.println("Car model: " + carModel);
        System.out.println("Car price: $" + carPrice);
    }
}
public class CarManagementSystem {
    private static final Scanner scan = new Scanner(System.in);
    private static final ArrayList<Car6> carList = new ArrayList<>();
    public static void main(String[] args) {
        int choice;
        do{
        System.out.print("\tCar Management System\n\n1. Add cars\n2. View cars\n3. Update car records\n4. Delete car records\n5. Exit\nEnter your choice: ");
        choice = scan.nextInt();
        switch(choice){
        case 1 -> addCars();
        case 2 -> viewCars();
        case 3 -> updateCarDetails();
        case 4 -> deleteCarDetails();
        case 5 -> System.out.println("Successfully exists.");
        default -> System.out.println("Invalid choice.\n");
        }
        }while(choice != 5);
    }

    private static void addCars(){
        System.out.print("Enter car ID: ");
        int carId = scan.nextInt();
        scan.nextLine();

        if (isDuplicateCarId(carId)) {
            System.out.println("Car is already exist with this ID.\n");
            return;
        }
        System.out.print("Enter car name: ");
        String carName = scan.nextLine();
        System.out.print("Enter car Model: ");
        int carModel = scan.nextInt();
        System.out.print("Enter car price: ");
        int carPrice = scan.nextInt();
        carList.add(new Car6(carId, carName, carModel, carPrice));
        System.out.println("Car addedd successfully.\n");
    }
    private static void viewCars(){
        if (carList.isEmpty()) {
            System.out.println("Showroom is empty.\n");
            return;
        }
        for(Car6 c : carList){
            c.displayCarDetails();
        }
    }
    private static void updateCarDetails(){
        if (carList.isEmpty()) {
            System.out.println("Showroom is empty.\n");
            return;
        }
        System.out.print("Enter car ID: ");
        int carId = scan.nextInt();
        scan.nextLine();

        Car6 car = findCarById(carId);
        if (car == null) {
            System.out.println("car with this ID not found.");
            return;
        }
        System.out.print("Enter new car ID: ");
        int newCarId = scan.nextInt();
        scan.nextLine();
        System.out.print("Enter new car name: ");
        String newCarName = scan.nextLine();
        System.out.print("Enter new car price: ");
        int newCarPrice = scan.nextInt();
        System.out.print("Enter new car model: ");
        int newCarModel = scan.nextInt();
        car.setCarId(newCarId);
        car.setCarName(newCarName);
        car.setCarModel(newCarModel);
        car.setCarPrice(newCarPrice);
        System.out.println("Record updated successfully.\n");
    }
    private static void deleteCarDetails(){
        if (carList.isEmpty()) {
            System.out.println("Shhowroom is empty.\n");
            return;
        }
       
        System.out.print("Enter car ID: ");
        int id = scan.nextInt();
        scan.nextLine();

        Car6 car = findCarById(id);
        if (car == null) {
            System.out.println("car with this ID not found.");
            return;
        }

        Iterator<Car6> itr = carList.iterator();
        
        while (itr.hasNext()) {
            Car6 c = itr.next();
            if(c.getCarId() == id){
              itr.remove();
              
              System.out.println("record deleted successfully.\n");
              break;
            }
        }
        
    }
    private static boolean isDuplicateCarId(int carId){
        return carList.stream().anyMatch(c -> c.getCarId() == carId);
    }
    private static Car6 findCarById(int carId){
        for(Car6 c : carList){
            if (carId == c.getCarId()) {
                return c;
            }
        }
        return null;
    }
}
