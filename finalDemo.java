class A2 {
  public void show(){
    System.out.println("in A2 show");
  }
}

class B2 extends A2{
  
  public void show(){
    super.show();
    System.out.println("in B2 show");
  }
}
public class finalDemo
{
  public static void main(String args[])
  {
  
  B2 obj = new B2();
  obj.show();
  
  }
}