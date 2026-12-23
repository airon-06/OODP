package workshop2;
class Animal {
    void sound() {
        System.out.println("Animal makes sound");
    }
}
class Dog extends Animal {
    void sound() {
        System.out.println("bark");
    }
}

class Cat extends Animal {
    void sound() {
        System.out.println("meow");
    }
}
public class q3 {
	public static void main(String[] args) {
        Dog d = new Dog();
        Cat c = new Cat();
        d.sound();
        c.sound();
    }
}
x