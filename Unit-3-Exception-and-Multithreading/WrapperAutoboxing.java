public class WrapperAutoboxing {
    public static void main(String[] args) {
        int number = 25;

        // Autoboxing: primitive to wrapper object
        Integer object = number;

        // Unboxing: wrapper object to primitive
        int value = object;

        System.out.println("Primitive: " + number);
        System.out.println("Wrapper object: " + object);
        System.out.println("Unboxed value: " + value);
        System.out.println("Maximum integer: " + Integer.MAX_VALUE);
    }
}