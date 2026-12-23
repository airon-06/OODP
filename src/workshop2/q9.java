package workshop2;

interface Runnable {
    void run();
}
class Caar implements Runnable {
    public void run() {
        System.out.println("the car runs.");
    }
}
public class q9 {
    public static void main(String[] args) {
        Caar c = new Caar();
        c.run();
    }
}