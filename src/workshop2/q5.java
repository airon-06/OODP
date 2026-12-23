package workshop2;
class Animalll {
    Animalll() {
        System.out.println("Animal");
    }
}
class Dogg extends Animalll {
    Dogg() {
        super();
        System.out.println("Dog");
    }
}
public class q5{
    public static void main(String[] args) {
        Dogg d = new Dogg();
    }
}
