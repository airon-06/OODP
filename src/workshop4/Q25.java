package workshop4;

import java.io.IOException;
public class Q25 {
    static void checkInput(int number) throws IOException {
        if (number < 0) {
            throw new IOException("Negative input is not allowed.");
        }
        System.out.println("Valid input.");
    }
    public static void main(String[] args) {
        try {
            checkInput(-5);
        } catch (IOException e) {
            System.out.println(e.getMessage());
        }
    }
}