package workshop4;

import java.io.File;
import java.io.FileNotFoundException;
import java.util.Scanner;
public class Q22 {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.print("Enter filename: ");
        String filename = input.nextLine();
        try {
            Scanner file = new Scanner(new File(filename));
            while (file.hasNextLine()) {
                System.out.println(file.nextLine());
            }
            file.close();
        } catch (FileNotFoundException e) {
            System.out.println("File not found.");
        }
        input.close();
    }
}