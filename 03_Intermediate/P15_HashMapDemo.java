// 15. HashMap - Key-Value pair storage (Dictionary jaisa)
import java.util.HashMap;

public class P15_HashMapDemo {
    public static void main(String[] args) {
        HashMap<String, Integer> studentMarks = new HashMap<>();

        studentMarks.put("Rahul", 85);
        studentMarks.put("Abhishek", 95);
        studentMarks.put("Priya", 90);

        System.out.println("Abhishek's Marks: " + studentMarks.get("Abhishek"));
        System.out.println("All Records: " + studentMarks);
    }
}
