package workshop4;

public class q10 {
	public static void main(String[] args) {
		UsageOfthrows us = new UsageOfthrows();
		try {
		us.calculation();}
		catch(ArithmeticException e) {
			System.out.println(e);
		}
	}
}

class UsageOfthrows{
	public void calculation() throws ArithmeticException {
		int a = 10/0;
	}
}
