package GitPractice;

public class Student2 {
    private String name;
    private int age;
    public void setName(String name) {
        this.name = name;
    }
    public void setAge(int age) {
        this.age = age;
    }
    public String getName() {
        return name;
    }
    public int getAge() {
        return age;
    }
    public static void main(String[] args) {
        Student2 s = new Student2();
        s.setName("Airon");
        s.setAge(20);
        System.out.println(s.getName());
        System.out.println(s.getAge());
    }
}
