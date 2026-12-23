package workshop4;

import java.io.IOException;

public class Q15 {
    static void methodC() throws IOException {
        throw new IOException("Problem in method C.");
    }
    static void methodB() throws IOException {
        methodC();
    }
    static void methodA() throws IOException {
        methodB();
    }
    public static void main(String[] args) {
        try {
            methodA();
        } catch (IOException e) {
            System.out.println("Exception handled in main: " + e.getMessage());
        }
    }
}