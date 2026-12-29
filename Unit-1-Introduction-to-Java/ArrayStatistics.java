import java.util.Scanner;

public class ArrayStatistics {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int[] numbers = new int[5];
        int sum = 0, largest, smallest;

        System.out.println("Enter 5 integers:");
        for (int i = 0; i < numbers.length; i++) {
            numbers[i] = sc.nextInt();
            sum += numbers[i];
        }

        largest = smallest = numbers[0];
        for (int n : numbers) {
            if (n > largest) largest = n;
            if (n < smallest) smallest = n;
        }

        System.out.println("Sum = " + sum);
        System.out.println("Average = " + (sum / 5.0));
        System.out.println("Largest = " + largest);
        System.out.println("Smallest = " + smallest);
        sc.close();
    }
}