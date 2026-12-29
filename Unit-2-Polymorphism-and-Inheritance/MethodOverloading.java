class Calculator {
    int add(int a, int b) {
        return a + b;
    }

    double add(double a, double b) {
        return a + b;
    }

    int add(int a, int b, int c) {
        return a + b + c;
    }
}

public class MethodOverloading {
    public static void main(String[] args) {
        Calculator calc = new Calculator();
        System.out.println("Two integers: " + calc.add(10, 20));
        System.out.println("Two decimals: " + calc.add(2.5, 3.5));
        System.out.println("Three integers: " + calc.add(10, 20, 30));
    }
}