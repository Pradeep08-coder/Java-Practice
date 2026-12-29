class Box<T> {
    private T value;

    void set(T value) {
        this.value = value;
    }

    T get() {
        return value;
    }
}

public class GenericClass {
    public static void main(String[] args) {
        Box<Integer> intBox = new Box<>();
        intBox.set(100);

        Box<String> stringBox = new Box<>();
        stringBox.set("Java Generics");

        System.out.println("Integer value: " + intBox.get());
        System.out.println("String value: " + stringBox.get());
    }
}