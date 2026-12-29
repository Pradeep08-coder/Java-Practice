public class GenericMethod {
    public static <T> void displayArray(T[] values) {
        for (T value : values) {
            System.out.print(value + " ");
        }
        System.out.println();
    }

    public static void main(String[] args) {
        Integer[] numbers = {10, 20, 30, 40};
        String[] names = {"Arun", "Bala", "Chitra"};

        System.out.print("Numbers: ");
        displayArray(numbers);
        System.out.print("Names: ");
        displayArray(names);
    }
}