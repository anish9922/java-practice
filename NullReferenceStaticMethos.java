public class NullReferenceStaticMethos {
    public static void main(String[] args) {
        Test obj2 = null;
        obj2.show();
    }
}

class Test{
    static void show(){
        System.out.println("Hello");
    }
}