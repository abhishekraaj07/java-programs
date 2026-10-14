// 10. Polymorphism (Method Overriding) - Ek method ke alag roop
public class P10_Polymorphism {
    public static void main(String[] args) {
        Shape s = new Circle(); // Polymorphic reference
        s.draw(); // Calls Circle's draw() at runtime
    }
}

class Shape {
    void draw() {
        System.out.println("Drawing a shape");
    }
}

class Circle extends Shape {
    @Override
    void draw() {
        System.out.println("Drawing a Circle");
    }
}
