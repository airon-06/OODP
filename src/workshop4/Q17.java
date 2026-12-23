package workshop4;

class InvalidMarkException extends Exception {
    InvalidMarkException(String message) {
        super(message);
    }
}
public class Q17 {
    static void checkMark(int mark) throws InvalidMarkException {
        if (mark < 0 || mark > 100) {
            throw new InvalidMarkException("Mark must be between 0 and 100.");
        }
    }
    public static void main(String[] args) {
        try {
            checkMark(120);
        } catch (InvalidMarkException e) {
            System.out.println("Checked exception: " + e.getMessage());
        }

        try {
            int result = 5 / 0;
        } catch (ArithmeticException e) {
            System.out.println("Unchecked exception: " + e);
        }
    }
}