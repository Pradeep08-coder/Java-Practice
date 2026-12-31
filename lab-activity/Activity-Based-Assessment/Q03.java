public class Q03 {
    public static void main(String[] args)throws Exception {
        class Box {
            int value;
            Box(int v) {
                value=v;
            }
        }
        System.out.println(new Box(42).value);
    }
}
