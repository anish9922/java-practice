public class NullPointerException {
    public static void main(String[] args) {
        String str = null;
        try{
            System.out.println(str.length());
        } catch (ArithmeticException e){
            System.out.println("ArithmeticException");
        } catch (Exception e){
            System.out.println("General");
        }
    }
}
