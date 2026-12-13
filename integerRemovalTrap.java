import java.util.*;
public class integerRemovalTrap {
    public static void main(String[] args) {
        List<Integer> list = new ArrayList<>(Arrays.asList(10, 20, 30));
        list.remove(Integer.valueOf(20));// This removes the element with the value 20 from the list, not the element at index 20

                // list.remove(0);// This would remove the element at index 0, which is 10

        System.out.println(list);
    }
}