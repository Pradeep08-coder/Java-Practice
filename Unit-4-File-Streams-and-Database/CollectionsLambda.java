import java.util.*;

public class CollectionsLambda {
    public static void main(String[] args) {
        List<String> names = new ArrayList<>(
            Arrays.asList("Kavi", "Arun", "Bala", "Deepa")
        );

        names.sort((a, b) -> a.compareTo(b));
        System.out.println("Sorted names:");
        names.forEach(name -> System.out.println(name));

        Set<Integer> uniqueNumbers = new HashSet<>(
            Arrays.asList(10, 20, 10, 30, 20)
        );
        System.out.println("Unique numbers: " + uniqueNumbers);

        Map<Integer, String> students = new HashMap<>();
        students.put(101, "Arun");
        students.put(102, "Bala");
        students.forEach((id, name) ->
            System.out.println(id + " : " + name)
        );
    }
}