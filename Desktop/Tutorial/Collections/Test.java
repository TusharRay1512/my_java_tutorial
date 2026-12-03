
// import java.util.ArrayList;
// import java.util.List;
import java.util.*;
public class Test {
    public static void main(String[] args) {
        System.out.println("Hello, World!");

        ///////////////////////
        List<String> list = new ArrayList<>();
        list.add("Item 1");
        list.add("Item 2");
        
        for(String item : list) {
            System.out.println(item);
        }

        //////////////////////
        Map<String, Integer> map = new HashMap<>();
        map.put("key1", 1);
        map.put("key2", 2);

        for(Map.Entry<String, Integer> entry : map.entrySet()) {
            System.out.println(entry.getKey() + ": " + entry.getValue());
        }

        ///////////////////
        Optional<String> optional = Optional.of("Optional Value");
        optional.ifPresent(value -> System.out.println("Optional contains: " + value));

        //////////////////////
        Set<String> set = new HashSet<>();
        set.add("Element 1");
        set.add("Element 2");

        for(String element : set) {
            System.out.println(element);
        }

        HashMap<Integer, String> map1 = new HashMap<>();

        map1.put(1, "Java");
        map1.put(2, "Spring Boot");

        HashSet<String> set1 = new HashSet<>();

        set1.add("Java");
        set1.add("Spring Boot");
        set1.add("Java");

        System.out.println(map1);
        System.out.println(set1);
    }
}