package workshop4;

public class q4 {

    public static void main(String [] args) {
        try {
            int a = 10/0;
            int arr[] = {1, 2, 3};
            System.out.println(arr[5]);
            String name = null;
            System.out.println(name.length());
        }
        catch(ArithmeticException e) {
            System.out.println("Arithmetic exception");
        }
        catch(ArrayIndexOutOfBoundsException e) {
            System.out.println("Array Index is Out Of Bounds");
        }
        catch(NullPointerException e) {
            System.out.println("NullPointer Exception");
        }
    }
}
