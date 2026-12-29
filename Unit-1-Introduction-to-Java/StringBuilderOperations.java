public class StringBuilderOperations {
    public static void main(String[] args) {
        StringBuilder text = new StringBuilder("Java");
        text.append(" Programming");
        System.out.println("After append: " + text);

        text.insert(5, "Language ");
        System.out.println("After insert: " + text);

        text.replace(0, 4, "Core Java");
        System.out.println("After replace: " + text);

        text.reverse();
        System.out.println("After reverse: " + text);
    }
}