package tutorial5;
interface Walkable{
	void walk();
}
class Legs{
	public void pain() {
		System.out.println("The leg pain is unbareable.");
	}
}
class Toes extends Legs implements Walkable{
	public void walk() {
		System.out.println("This helps in walking");
	}
}
class Hand extends Legs{
	public void punch() {
		System.out.println("This helps in punching. ");
	}
}
public class Q3 {
	public static void main(String [] args) {
		Toes t = new Toes();
		Hand h = new Hand();
		letToesWalk(t);
		h.punch();
	}
	public static void letToesWalk(Walkable leg) {
		leg.walk();
	}
}
