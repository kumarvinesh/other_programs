abstract class O {
    int a;

    public O(int a) {
        this.a = a;
    }

    abstract void h();
}

class Hello5 extends O {

    public Hello5(int a) {
        super(a);
    }

    @Override
    void h() {
        System.out.println("Method h() implemented with value: " + a);
    }
}

public class objectPass {
    public static void main(String[] args) {
        O obj = new Hello5(6);
        obj.h(); // Call the implemented method
    }
}
