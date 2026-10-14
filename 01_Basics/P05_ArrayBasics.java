// 5. Arrays - Ek sath multiple values store karna aur unka Sum nikalna
public class P05_ArrayBasics {
    public static void main(String[] args) {
        int[] numbers = {10, 20, 30, 40, 50};
        int sum = 0;

        // Enhanced for-each loop
        for (int num : numbers) {
            sum += num;
        }

        System.out.println("Array Elements: 10, 20, 30, 40, 50");
        System.out.println("Total Sum: " + sum);
    }
}
