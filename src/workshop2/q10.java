package workshop2;
interface Swimable {
    void swim();
}
interface Flyyable {
    void fly();
}
class Duck implements Swimable, Flyyable {
    public void swim() {
        System.out.println("Duck swims.");
    }

    public void fly() {
        System.out.println("Duck flies.");
    }
}
public class q10 {
    public static void main(String[] args) {
        Duck d = new Duck();

        d.swim();
        d.fly();
    }
}