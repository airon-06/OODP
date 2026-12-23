package workshop5;

interface Guitar {
	void shape();
}
class Superstrat implements Guitar{
	public void shape() {
		System.out.println("This shape is superstrat.");
	}
}
class Lespaul implements Guitar{
	public void shape() {
		System.out.println("This shape is les paul.");
	}
}
class Shapes {
	void drawShape(Guitar shape) {
		shape.shape();
	}
}
public class Q2 {
	public static void main(String [] args) {
		Shapes s = new Shapes();
		Guitar Superstrat =  new Superstrat();
		Guitar Lespaul = new Lespaul();
		s.drawShape(Superstrat);
		s.drawShape(Lespaul);
	}
}
