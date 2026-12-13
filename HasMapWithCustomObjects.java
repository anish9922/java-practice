import java.util.*;

    
        class Employee{
            int id;

            Employee(int id){
                this.id = id;
            }
        }
public class HasMapWithCustomObjects {
    public static void main(String[] args) {
        Map<Employee, String> map = new HashMap<>();
        map.put(new Employee(1), "A");
        map.put(new Employee(1), "B");

        System.out.println(map.size()); // Output: 2
}
}