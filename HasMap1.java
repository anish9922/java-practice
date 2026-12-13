import java.util.*;
public class HasMap1 {
    public static void main(String[] args) {
        Map<String, Integer> map = new HashMap<>();
        map.put(null, 10);
        map.put(null, 20);
        System.out.println(map.size()); // Output: 1
        System.out.println(map.get(null)); // Output: 20
    }
}
