package workshop4;

public class q3 {
    public static void main(String[] args) {
        try {
            int a = 10 / 0;
        } catch (ArithmeticException e) {
            System.out.println("Arithmetic Exception");
        }
        try {
            int arr[] = {1, 2, 3};
            System.out.println(arr[5]);
        } catch (ArrayIndexOutOfBoundsException e) {
            System.out.println("Array Index Out Of Bounds Exception");
        }
        try {
            String name = null;
            System.out.println(name.length());
        } catch (NullPointerException e) {
            System.out.println("Null Pointer Exception");
        }
        try {
            java.io.FileReader file = new java.io.FileReader("abc.txt");
        } catch (java.io.IOException e) {
            System.out.println("IO Exception");
        }
    }
}