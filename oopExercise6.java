class Engine{
    void start(){
    System.out.println("Engine has been started");
    }
}
class Car3{
  Engine engine1 = new Engine();
  void startCar(){
   engine1.start();
  }
}
public class oopExercise6 {
    public static void main(String[] args) {
        Car3 car = new Car3();
        car.startCar();
    }
}
