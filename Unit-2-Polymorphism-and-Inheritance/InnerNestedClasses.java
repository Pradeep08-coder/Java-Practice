class Outer {
    private String message = "Message from outer class";

    class Inner {
        void display() {
            System.out.println(message);
        }
    }

    static class Nested {
        void display() {
            System.out.println("Static nested class");
        }
    }
}

public class InnerNestedClasses {
    public static void main(String[] args) {
        Outer outer = new Outer();
        Outer.Inner inner = outer.new Inner();
        inner.display();

        Outer.Nested nested = new Outer.Nested();
        nested.display();
    }
}