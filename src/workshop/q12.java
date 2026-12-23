package workshop;
class Rectangle {
    double width;
    double height;
    Rectangle(double width, double height) {
        this.width = width;
        this.height = height;
    }
    public String toString() {
        return "Width: " + width + ", Height: " + height;
    }
}
public class q12 {
	public static void main(String[] args) {
        Rectangle rectangle = new Rectangle(37, 17);
        System.out.println(rectangle);
    }
}
