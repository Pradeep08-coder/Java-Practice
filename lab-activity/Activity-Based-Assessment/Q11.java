public class Q11 {
    public static void main(String[] args)throws Exception {
        class A {
            A(String s) {
                System.out.println("Parent "+s);
            }
        }
        class B extends A {
            B() {
                super("constructor");
            }
        }
        new B();
    }
}
