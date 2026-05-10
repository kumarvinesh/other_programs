class Person2{
    String name;
    int age;

    Person2(String name, int age){
    this.name = name;
    this.age = age;
    }
    void displayPerson(){
        System.out.println("name: " + name + "," + " Age: " + age);
    }
}

class Student extends Person2{

    int studentID = 1;
    Student(String name, int age){
    super(name, age);
    }
    void study(){
        System.out.println("student ID: " + studentID);
        System.out.println("Student is studying");
    }

}

class GraduateSchool extends Student{
    GraduateSchool(String name, int age){
    super(name,age);
    }
    String thesisTitle = "AI impact on today's generation";
    void writeThesis(){
        System.out.println("writing thesis on AI");
    }
}




public class inherit {
    public static void main(String[] args) {
        GraduateSchool gs = new GraduateSchool("vinesh kumar", 22);
        gs.displayPerson();
        gs.study();
        gs.writeThesis();
    }
}
