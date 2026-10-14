// 6. Methods (Functions) - Code reuse karne ke liye
public class P06_Methods {

    // Do numbers ko add karne ka simple function
    static int add(int a, int b) {
        return a + b;
    }

    public static void main(String[] args) {
        int result = add(25, 15);
        System.out.println("Sum of 25 + 15 = " + result);
    }
}
