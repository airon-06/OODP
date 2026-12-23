package workshop5;

public class Dependency {
	public static void main(String [] args) {
		Esewa e = new Esewa();
		LaxmiBank l = new LaxmiBank();
		Payment p = new Payment(l);
		p.pays();
		
	}
}
interface mainP{
	void pay();
}
class Payment{
	private mainP main;
	public Payment(mainP main) {
		this.main = main;
	}
	public void pays() {
		main.pay();
	}
}
class Esewa implements mainP{
	public void pay() {
		System.out.println("Esewa payment.");
	}
}
class Paypal implements mainP{
	public void pay() {
		System.out.println("Paypal payment.");
	}
}
class LaxmiBank implements mainP{
	public void pay() {
		System.out.println("Laxmi bank payment");
	}
}