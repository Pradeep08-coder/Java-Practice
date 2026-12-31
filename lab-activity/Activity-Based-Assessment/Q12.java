public class Q12 {
    public static void main(String[] args)throws Exception {
        class A {
            int x=8;
            static void show(A a) {
                System.out.println(a.x);
            }
        }
        A.show(new A());
    }
}
