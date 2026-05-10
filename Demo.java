class Person {
  private String name;
  private int age;

  // Getter method to access private variable
  public String getName() {
      return name;
  }

  // Setter method to modify private variable
  public void setName(String name) {
      this.name = name;
  }

  public int getAge() {
      return age;
  }

  public void setAge(int age) {
      if (age > 0) { // Validation to prevent negative age
          this.age = age;
      } else {
          System.out.println("Age must be a positive number.");
      }
  }
}

public class Demo {
  public static void main(String[] args) {
      Person p = new Person();
      p.setName("Vinesh");
      p.setAge(22);

      System.out.println("Name: " + p.getName());
      System.out.println("Age: " + p.getAge());
  }
}
