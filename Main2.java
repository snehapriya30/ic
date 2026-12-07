
class Calculator {

    int add(int a, int b) {
        return a + b;
    }

    int add(int a, int b, int c) {
        return a + b + c;
    }

    double add(double a, double b) {
        return a + b;
    }

    double add(int a, double b) {
        return a + b;
    }

    int multiply(int a, int b) {
        return a * b;
    }

    int multiply(int a, int b, int c) {
        return a * b * c;
    }

    double multiply(double a, double b) {
        return a * b;
    }

    double multiply(int a, double b) {
        return a * b;
    }
}

public class Main2 {
    public static void main(String[] args) {
        Calculator c = new Calculator();

        System.out.println("Add 2 integers: " + c.add(10, 20));
        System.out.println("Add 3 integers: " + c.add(10, 20, 30));
        System.out.println("Add doubles: " + c.add(10.5, 20.5));
        System.out.println("Add different types: " + c.add(10, 5.5));

        System.out.println("Multiply 2 integers: " + c.multiply(5, 4));
        System.out.println("Multiply 3 integers: " + c.multiply(2, 3, 4));
        System.out.println("Multiply doubles: " + c.multiply(2.5, 4.0));
        System.out.println("Multiply different types: " + c.multiply(5, 2.5));
    }
}
