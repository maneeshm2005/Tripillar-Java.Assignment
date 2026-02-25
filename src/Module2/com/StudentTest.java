package Module2.com;
class Student {
    String name;
    int age;
    Student() {
        name = "Maneesh";
        age = 21;
    }
    Student(String n, int a) {
        name = n;
        age = a;
    }
    void display() {
        System.out.println("Name: " + name + ", Age: " + age);
    }
}
public class StudentTest {
    public static void main(String[] args) {
        Student s1 = new Student();
        Student s2 = new Student("Rahul", 20);
        s1.display();
        s2.display();
    }
}