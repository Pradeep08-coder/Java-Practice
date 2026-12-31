public class Q17 {
    public static void main(String[] args)throws Exception {
        class A {
            void show() {
                System.out.println("Single inheritance");
            }
        }
        class B extends A {
        }
        new B().show();
        System.out.println("Multiple inheritance of classes is not supported.");
    }
}
