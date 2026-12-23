package workshop4;
import java.util.Scanner;
public class q6 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter a number: ");
        double number = sc.nextDouble();

        try {
            if (number < 0) {
                throw new NegativePointerException();
            }
        } catch (Exception e) {
            System.out.println(e);
        }
    }
}

class NegativePointerException extends RuntimeException {
    public NegativePointerException() {
        super("Dont put negative number");
    }
}
