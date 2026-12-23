package workshop2;

interface A {
    default void show() {
        System.out.println("Default method from A");
    }
}
interface B {
    default void show() {
        System.out.println("Default method from B");
    }
}
class C implements A, B {
    public void show() {
        A.super.show();
        B.super.show();
        System.out.println("Conflict resolved in C");
    }
}
public class q12 {
    public static void main(String[] args) {
        C obj = new C();
        obj.show();
    }
}