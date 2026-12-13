// import java.util.*;
// public class ConcurrentModificationException {
//     public static void main(String[] args) {
//         List<Integer> list = new ArrayList<>(Arrays.asList(1, 2, 3));
//         for (Integer i : list) {
//             if (i == 2) {
//                 list.remove(i); 
//             }
//         }
//         System.out.println(list);
//     }
// }
import java.util.ArrayList;

public class ConcurrentModificationException {
    public static void main(String[] args) {

        ArrayList<String> names = new ArrayList<>();

        names.add("Anish");
        names.add("Rahul");
        names.add("Amit");
        names.add("Rohit");

        for (String name : names) {
            if (name.equals("Amit")) {
                names.remove(name);
            }
        }

        System.out.println(names);
    }
}