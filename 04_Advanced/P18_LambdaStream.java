// 18. Lambda & Stream API - Modern Java (1-line filtering)
import java.util.List;

public class P18_LambdaStream {
    public static void main(String[] args) {
        List<Integer> nums = List.of(1, 2, 3, 4, 5, 6, 7, 8);

        System.out.println("Even Numbers using Stream & Lambda:");
        // Filter even numbers and print each
        nums.stream()
            .filter(n -> n % 2 == 0)
            .forEach(n -> System.out.print(n + " "));
        System.out.println();
    }
}
