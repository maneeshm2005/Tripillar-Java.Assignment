package Module3.com;
class Calculator {
    int multiply(int a, int b) {
        return a * b;
    }
    int multiply(int a, int b, int c) {  // Overloading
        return a * b * c;
    }
}
class AdvancedCalculator extends Calculator {
    int multiply(int a, int b) {  // Overriding
        System.out.println("Overridden method");
        return a * b;
    }
}
public class Difference {
    public static void main(String[] args) {
        AdvancedCalculator obj = new AdvancedCalculator();
        System.out.println("multiplication of 2 numbers: "+obj.multiply(2, 3));
        System.out.println("multiplication of 3 numbers: "+obj.multiply(2, 3, 4));
    }
}