package workshop4;
import java.util.ArrayList;
public class q1 {
	public static void main(String []args) {
		ArrayList<String> list = new ArrayList<String>();
		try{
			int a = 10/0;
		}
		catch(ArithmeticException e) {
			System.out.println(e);
		}
//		finally {
//			System.out.println("Hi");
//		}
		try {
			while (true) {
				String s = "Hello";
			}
		}
		catch(OutOfMemoryError e) {
			System.out.println(e);
		}
	}
}
