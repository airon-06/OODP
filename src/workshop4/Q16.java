package workshop4;

public class Q16 {
    static void checkNumber() {
        try {
            int result = 10 / 0;
        } catch (ArithmeticException e) {
            System.out.println("Exception caught and rethrown.");
            throw e;
        }
    }
    public static void main(String[] args) {
        try {
            checkNumber();
        } catch (ArithmeticException e) {
            System.out.println("Handled in main.");
        }
    }
}