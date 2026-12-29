import java.util.Scanner;

public class ControlFlowOperators {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter an integer: ");
        int n = sc.nextInt();

        System.out.println("Even or odd: " + (n % 2 == 0 ? "Even" : "Odd"));
        System.out.println("Positive, negative or zero: "
                + (n > 0 ? "Positive" : n < 0 ? "Negative" : "Zero"));

        System.out.println("Numbers from 1 to " + n + ":");
        for (int i = 1; i <= n; i++) {
            System.out.print(i + " ");
        }
        System.out.println();

        int choice = n % 3;
        switch (choice) {
            case 0: System.out.println("Divisible by 3"); break;
            case 1: System.out.println("Remainder is 1"); break;
            default: System.out.println("Remainder is 2");
        }
        sc.close();
    }
}