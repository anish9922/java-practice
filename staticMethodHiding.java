class A {
     void show() {
        System.out.println("A");
    }
}

class B extends A {
     void show() {
        System.out.println("B");
    }
}

public class staticMethodHiding {
    public static void main(String[] args) {
        A obj1 = new B();
        System.out.println(obj1);
}
}