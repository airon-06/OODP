package workshop2;

interface Readable {
    void read();
}
interface Writable {
    void write();
}
class Book implements Readable, Writable {
    public void read() {
        System.out.println("read");
    }
    public void write() {
        System.out.println("write");
    }
}
public class q11 {
    public static void main(String[] args) {
        Book b = new Book();
        b.read();
        b.write();
    }
}