package workshop4;

public class Q20 {
    static void readData() throws Exception {
        try {
            int result = 10 / 0;
        } catch (ArithmeticException e) {
            throw new Exception("Could not process the data.", e);
        }
    }
    public static void main(String[] args) {
        try {
            readData();
        } catch (Exception e) {
            System.out.println(e.getMessage());
            System.out.println("Original cause: " + e.getCause());
        }
    }
}