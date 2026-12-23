package workshop4;

public class Q7 {
    public static void main(String[] args) {
        try {
            int[] numbers = {10, 20};
            int result = 10 / 0;
            System.out.println(numbers[5]);
            System.out.println(result);
        } catch (ArithmeticException e) {
            System.out.println("Cannot divide by zero.");
        } catch (ArrayIndexOutOfBoundsException e) {
            System.out.println("Invalid array position.");
        } catch (Exception e) {
            System.out.println("Other exception occurred.");
        }
    }
}