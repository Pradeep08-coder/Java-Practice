import java.time.LocalDate;
import java.time.LocalTime;
import java.time.format.DateTimeFormatter;

public class StringDateTime {
    public static void main(String[] args) {
        String name = "java programming";
        System.out.println("Original: " + name);
        System.out.println("Uppercase: " + name.toUpperCase());
        System.out.println("Length: " + name.length());
        System.out.println("Contains Java: " + name.toLowerCase().contains("java"));

        LocalDate date = LocalDate.now();
        LocalTime time = LocalTime.now();
        System.out.println("Date: " + date.format(DateTimeFormatter.ofPattern("dd-MM-yyyy")));
        System.out.println("Time: " + time);
    }
}