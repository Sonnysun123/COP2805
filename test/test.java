package test;
import java.util.Collection;
public class test {
    public static void main(String[] args) {
        Map<String, Integer> test = new HashMap<>();
        test.put("a", 1);
        Collection<Integer> values = test.values();
        for (Integer obj : values) {
            System.out.println(obj);
        }
    }
}
