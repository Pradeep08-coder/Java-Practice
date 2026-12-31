public class Q06 {
    public static void main(String[] args)throws Exception {
        class A {
            final int id;
            A(int i) {
                id=i;
            }
        }
        System.out.println(new A(5).id);
    }
}
