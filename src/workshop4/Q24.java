package workshop4;

public class Q24 {
    public static void main(String[] args) {
        int[] numbers = {10, 20, 30};
        for (int i = 0; i < 4; i++) {
            try {
                System.out.println("Value: " + numbers[i]);
            } catch (ArrayIndexOutOfBoundsException e) {
                System.out.println("Invalid position. Skipping it.");
            }
        }
        System.out.println("Program continues normally.");
    }
}
