package workshop2;
class Person{
	void displayInfo() {
		System.out.println("Display Info");
		
	}
}
class Employee extends Person{
	void displayRole() {
		System.out.println("The role of employee.");
	}
}
class Manager extends Employee{
	void displayDepartment(){
		System.out.println("This is department");
	}
}
public class q2 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Employee e = new Employee ();
		Manager m = new Manager ();
		e.displayRole();
		m.displayDepartment();
	}

}
