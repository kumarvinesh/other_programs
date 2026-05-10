class Animal{
    void makeSound(){
        
    }
}

class Dog extends Animal{
    @Override
    void makeSound(){
        System.out.println("Dog barks.");
    }
}

class Cat extends Animal{
    @Override
    void makeSound(){
        System.out.println("Cat meows.");
    }
}

class Bird  extends Animal{
    @Override
    void makeSound(){
        System.out.println("Bird chirps.");
    }
}



public class polyExample4{
    public static void main(String[] args) {

        Animal[] animals = { new Dog(), new Cat(), new Bird()};

       for (Animal a : animals) {
        a.makeSound();
       }

        
    }
}