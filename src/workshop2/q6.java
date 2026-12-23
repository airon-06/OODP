package workshop2;

class Vehiclee {
    void start() {
        System.out.println("Vehicle start.");
    }
}
class Carr extends Vehiclee {
    void start() {
        super.start();
        System.out.println("Car start.");
    }
}
public class q6 {
    public static void main(String[] args) {
        Carr c = new Carr();
        c.start();
    }
}
