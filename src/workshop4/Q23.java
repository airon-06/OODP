package workshop4;

class InvalidAgeException extends Exception {
    InvalidAgeException(String message) {
        super(message);
    }
}
class InvalidNameException extends Exception {
    InvalidNameException(String message) {
        super(message);
    }
}
public class Q23 {
    static void register(String name, int age)
            throws InvalidAgeException, InvalidNameException {
        if (name == null || name.isEmpty()) {
            throw new InvalidNameException("Name cannot be empty.");
        }
        if (age < 18) {
            throw new InvalidAgeException("Age must be 18 or above.");
        }
        System.out.println("Registration successful.");
    }
    public static void main(String[] args) {
        try {
            register("", 16);
        } catch (InvalidNameException e) {
            System.out.println(e.getMessage());
        } catch (InvalidAgeException e) {
            System.out.println(e.getMessage());
        }
    }
}