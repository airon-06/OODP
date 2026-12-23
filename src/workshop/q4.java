package workshop;
import java.util.Scanner;

public class q4{
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter the side length: ");
        double side = sc.nextDouble();
        double area = side * side;
        System.out.println("Area of square: " + area);
        sc.close();
    }
}