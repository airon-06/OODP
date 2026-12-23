package workshop4;

public class Q11 {
    public static void main(String[] args) {
        try {
            int result = 10 / 2;
            System.out.println(result);
        } catch (ArithmeticException e) {
            System.out.println("An error occurred.");
        } finally {
            System.out.println("Finally block always runs.");
        }
    }
}
