// 13. Exception Handling - Program crash hone se bachana (try-catch)
public class P13_ExceptionHandling {
    public static void main(String[] args) {
        try {
            int a = 10;
            int b = 0;
            int result = a / b; // ArithmeticException
            System.out.println("Result: " + result);
        } catch (ArithmeticException e) {
            System.out.println("Error: Zero se divide nahi kar sakte!");
        } finally {
            System.out.println("Finally block: Yeh line hamesha chalegi.");
        }
    }
}
