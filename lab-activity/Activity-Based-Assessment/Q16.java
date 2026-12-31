public class Q16 {
    public static void main(String[] args)throws Exception {
        final class Utility {
            void show() {
                System.out.println("Final class object created");
            }
        }
        new Utility().show();
    }
}
