package workshop4;

public class Q12 {
    static int test() {
        try {
            System.out.println("Inside try.");
            return 1;
        } finally {
            System.out.println("Finally runs before the method returns.");
        }
    }
    public static void main(String[] args) {
        System.out.println("Returned value: " + test());
    }
}