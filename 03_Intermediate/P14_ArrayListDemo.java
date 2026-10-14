// 14. ArrayList - Dynamic size list (Elements add & remove karna)
import java.util.ArrayList;

public class P14_ArrayListDemo {
    public static void main(String[] args) {
        ArrayList<String> fruits = new ArrayList<>();

        fruits.add("Apple");
        fruits.add("Mango");
        fruits.add("Banana");

        fruits.remove("Banana"); // Ek item hataya

        System.out.println("Fruit List: " + fruits);
        System.out.println("Total Fruits: " + fruits.size());
    }
}
