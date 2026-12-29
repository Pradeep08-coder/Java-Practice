import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

public class JavaStreamsAPI {
    public static void main(String[] args) {
        List<Integer> numbers = Arrays.asList(5, 12, 7, 20, 3, 18);

        List<Integer> evenSquares = numbers.stream()
            .filter(n -> n % 2 == 0)
            .map(n -> n * n)
            .collect(Collectors.toList());

        int sum = numbers.stream()
            .mapToInt(Integer::intValue)
            .sum();

        System.out.println("Even number squares: " + evenSquares);
        System.out.println("Sum of all numbers: " + sum);
    }
}