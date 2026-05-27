//Compile time Polymorphism.
class Calculator {

    // Method with 2 int parameters
    void add(int a, int b) {
        System.out.println("Sum of integers: " + (a + b));
    }

    // Method with 3 int parameters
    void add(int a, int b, int c) {
        System.out.println("Sum of three integers: " + (a + b + c));
    }

    // Method with double parameters
    void add(double a, double b) {
        System.out.println("Sum of doubles: " + (a + b));
    }
}
public class Main {
    public static void main(String[] args) {
        Calculator obj = new Calculator();
        obj.add(10, 20); // calls add(int, int)
        obj.add(5, 10, 15); // calls add(int, int, int)
        obj.add(2.5, 3.5); // calls add(double, double)
    }
}