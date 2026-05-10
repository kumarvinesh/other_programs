public class ChatGptEx1{
public static void main(String[] args) {
        Car2 car = new Car2("Mehran VX", 2008, 550000, 1);
        Customer customer = new Customer("Kashif", 1, 20000);
        Employee6 emp = new Employee6("Henry", 1, "Manager");

        car.setCarName("Toyota Corolla");
        car.setCarModel(2009);
        car.setCarPrice(3000);
        car.setCarId(1);
        car.displayInfo();

    
        customer.setCustomerName("Ahmed");
        customer.setCustomerId(2);
        customer.setBudget(5000);
        customer.canBuy(car);

        emp.setEmpName("Nisham");
        emp.setEmpId(1);
        emp.setEmpPosition("Senior Manager");
        emp.sellCar(car, customer);

       
    }
}