public class Q15 {
    public static void main(String[] args)throws Exception {
        class A {
            A() {
                System.out.println("Parent first");
            }
        }
        class B extends A {
            B() {
                System.out.println("Child second");
            }
        }
        new B();
    }
}
