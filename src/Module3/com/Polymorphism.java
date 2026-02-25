package Module3.com;
class Shape {
    void draw() {
        System.out.println("Drawing shape");
    }
}
class Circle extends Shape {
    void draw() {
        System.out.println("Drawing circle");
    }
}
class Rectangle extends Shape {
    void draw() {
        System.out.println("Drawing rectangle");
    }
}public class Polymorphism {
    public static void main(String[] args) {
        Shape s;
        s = new Circle();
        s.draw();
        s = new Rectangle();
        s.draw();
    }
}