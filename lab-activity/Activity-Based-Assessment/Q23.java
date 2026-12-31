public class Q23 {
    public static void main(String[] args)throws Exception {
        class Box {
            int value=1;
        }
        final Box b=new Box();
        b.value=2;
        System.out.println(b.value+"; reference cannot be reassigned");
    }
}
