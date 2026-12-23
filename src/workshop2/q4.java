package workshop2;
interface Flyable {
    void fly();
}
class Animall {
    void eat() {
        System.out.println("this animal eats");
    }
}
class Bird implements Flyable {
    public void fly() {
        System.out.println("this bird flies");
    }
}
class Eagle extends Animal implements Flyable {
    public void fly() {
        System.out.println("eagle flies.");
    }
}
public class q4 {
	public static void main(String[] args) {
		Eagle e = new Eagle();
//		e.eat();
		e.fly();
	}
}
