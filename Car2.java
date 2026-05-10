public class Car2 {
   private String carName;
   private int carModel;
   private int carPrice;
   private int carId;

  public Car2(String carName, int carModel, int carPrice, int carId){
  this.carId = carId;
  this.carName = carName;
  this.carModel = carModel;
  this.carPrice = carPrice;
  }

 public void setCarName(String carName){
    this.carName = carName;
  }

 public void setCarPrice(int carPrice){
    this.carPrice = carPrice;
  }
 public void setCarId(int carId){
    this.carId = carId;
  }
 public void setCarModel(int carModel){
    this.carModel = carModel;
  }

 public String getCarName(){
    return carName;
  }

  public int getCarId(){
    return carId;
  }

  public int getCarModel(){
    return carModel;
  }

  public int getCarPrice(){
    return carPrice;
  }

    void displayInfo(){
       System.out.println("Car Id: " + getCarId());
       System.out.println("Car Name: " + getCarName());
       System.out.println("Car Model: " + getCarModel());
       System.out.println("Car Price: $" + getCarPrice());
       System.out.println();
    }
    
    
}
