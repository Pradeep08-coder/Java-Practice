public class Q10 {
    public static void main(String[] args)throws Exception {
        class A {
            final void show() {
                System.out.println("Inherited final method");
            }
        }
        class B extends A {
        }
        new B().show();
    }
}
