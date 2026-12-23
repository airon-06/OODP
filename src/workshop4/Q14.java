package workshop4;

public class Q14 {
    public static void main(String[] args) {
        try {
            int[] numbers = {1, 2, 3};
            int result = 10 / 0;
            System.out.println(numbers[5]);
            System.out.println(result);
        } catch (ArithmeticException | ArrayIndexOutOfBoundsException e) {
            System.out.println("An arithmetic or array error occurred.");
        }
    }
}
