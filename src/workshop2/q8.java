package workshop2;
abstract class Appliance {
    void turnOn() {
        System.out.println("it is on.");
    }

    abstract void operate();
}
class WashingMachine extends Appliance {
    void operate() {
        System.out.println("washing machine is operating.");
    }
}
public class q8 {
    public static void main(String[] args) {
        WashingMachine w = new WashingMachine();
        w.turnOn();
        w.operate();
    }
}
