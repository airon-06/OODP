package tutorial5;
interface Playable {
	void play();
}
interface Grabbable{
	void grab();
}
class Gamer implements Playable, Grabbable{
	public void play() {
		System.out.println("The gamer plays games. ");
	}
	public void grab() {
		System.out.println("The gamer grabs the controller. ");
	}
}
class Player2 implements Grabbable{
	public void grab() {
		System.out.println("Player 2 also grabs the controller. ");
	}
}
public class Q4 {
	public static void main(String [] args) {
		Grabbable gamer = new Gamer();
		Grabbable player2 = new Player2();
		gamer.grab();
		((Playable)gamer).play();
		player2.grab();
	}
}
