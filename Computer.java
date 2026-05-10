class A1 {
public void show1()

{
  System.out.println("in A1 show");
}
}

class B1 extends A1 {
  public void show2(){
    System.out.println("in B1 show");
  }
}

public class Computer {
  public static void main(String args[]) {
   A1 obj = new B1();
   obj.show1();

   B1 obj1 = (B1) obj;
   obj1.show2();
  }
}
