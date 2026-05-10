abstract class Animal4{
   abstract  void makeSound();
   abstract void eat();
   abstract void sleep();
}

class Dog4 extends  Animal4{
    @Override
    void makeSound(){
        System.out.println("Dog says bow bow");
    }
    @Override
    void eat(){
        System.out.println("dog eats meat");
    }
    @Override
    void sleep(){
        System.out.println("dog is sleeping");
    }
}
class Cat4 extends Animal4{
    @Override
    void makeSound(){
        System.out.println("cat says meow meow");
    }
    @Override
    void eat(){
        System.out.println("cat eats cat food");
    }
    @Override
    void sleep(){
        System.out.println("cat is sleeping");
    }
}
public class oopExercise3 {
    public static void main(String[] args) {
        Animal4 d = new Dog4();
        d.makeSound();
        d.eat();
        d.sleep();
        Animal4 cat = new Cat4();
        cat.makeSound();
        cat.eat();
        cat.sleep();
    }
}
