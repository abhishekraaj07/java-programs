// 7. Class & Object - Blueprint aur Real instance
public class P07_ClassAndObject {
    public static void main(String[] args) {
        Student s1 = new Student();
        s1.name = "Abhishek";
        s1.rollNo = 101;
        s1.display();
    }
}

class Student {
    String name;
    int rollNo;

    void display() {
        System.out.println("Student: " + name + " | Roll No: " + rollNo);
    }
}
