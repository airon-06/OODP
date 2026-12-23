package workshop4;
import java.util.Arrays;
public class q8 {
	public static void main(String [] args) {
		try {
			int a = 47;
			int b = 0;
			try {
				int c = a/b;
			}
			catch(ArithmeticException e) {
				System.out.println("The number is not divisible");
			}
			int array[] = {1,3,5};
			System.out.println(array[5]);
		}
		catch(ArrayIndexOutOfBoundsException e) {
			System.out.println("Array index is out of bounds");
		}
	}
}
