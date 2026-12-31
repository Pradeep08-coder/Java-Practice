public class Q20 {
    static {
        System.out.println("Static block executes before main.");
    }
    public static void main(String[]args) {
        System.out.println("Main method executes after static block.");
    }
}
