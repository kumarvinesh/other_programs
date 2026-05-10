// class A3
// {
// int a = 5;
// }
// class B3 extends A3
// {
// int a = 7;
// void show()
// {
//   System.out.println(this.a);
//   System.out.println(super.a);
// }
// }
// public class polyDemo
// {
// public static void main(String args[])
// {
// B3 obj = new B3();
// obj.show();
// }
// }

// abstract class Payment {
//   abstract void makePayment(double amount);
// }

// class CreditCard extends Payment {
//   void makePayment(double amount) {
//     System.out.println("Paid " + amount + "$ using Credit Card.");
//   }
// }

// class PayPal extends Payment {
//   void makePayment(double amount) {
//     System.out.println("Paid " + amount + "$ using PayPal.");
//   }
// }

// public class polyDemo {
//   public static void main(String[] args) {
//     Payment payment1 = new CreditCard();
//     payment1.makePayment(100.50); // Calls CreditCard's method

//     Payment payment2 = new PayPal();
//     payment2.makePayment(200.75); // Calls PayPal's method
//   }
// }


// abstract class Payment {
//   abstract void processPayment(int amount);

//   void printReceipt() {
//       System.out.println("Receipt printed.");
//   }
// }

// class CreditCard extends Payment {
//   void processPayment(int amount) {
//       System.out.println("Processing Credit Card payment: " + amount + "$");
//   }
// }

// class PayPal extends Payment {
//   void processPayment(int amount) {
//       System.out.println("Processing PayPal payment: " + amount + "$");
//   }
// }

// public class polyDemo {
//   public static void main(String[] args) {
//       Payment p1 = new CreditCard();
//       p1.processPayment(100);
//       p1.printReceipt();

//       Payment p2 = new PayPal();
//       p2.processPayment(200);
//       p2.printReceipt();
//   }
// }



