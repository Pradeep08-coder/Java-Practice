public class Q24 {
    public static void main(String[] args)throws Exception {
        class A {
            A(int n) {
                System.out.println("Parent "+n);
            }
        }
        class B extends A {
            B() {
                super(9);
            }
        }
        new B();
    }
}
