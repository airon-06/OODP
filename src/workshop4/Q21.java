package workshop4;

import java.io.FileReader;
import java.io.IOException;
public class Q21 {
    public static void main(String[] args) {
        FileReader reader = null;
        try {
            reader = new FileReader("data.txt");
            System.out.println("File opened successfully.");
            System.out.println((char) reader.read());
        } catch (IOException e) {
            System.out.println("File error: " + e.getMessage());
        } finally {
            try {
                if (reader != null) {
                    reader.close();
                    System.out.println("File closed.");
                }
            } catch (IOException e) {
                System.out.println("Could not close the file.");
            }
        }
    }
}