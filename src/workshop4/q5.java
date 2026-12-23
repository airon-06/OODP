package workshop4;
import java.io.*;
public class q5 {
	public static void main(String [] args) {
		try {
			FileReader fr = new FileReader("java.txt");
			System.out.println("The file as successfully opened.");
		}
		catch(FileNotFoundException e) {
			System.out.println("Error opening the file.");
		}
		
		try {
			int a = 100;
			int b = 0;
			int div = a/b;
			System.out.println("Result:" + div);
		}
		catch(ArithmeticException e) {
			System.out.println("The number cannot be divided by 0.");
		}
	}
}
