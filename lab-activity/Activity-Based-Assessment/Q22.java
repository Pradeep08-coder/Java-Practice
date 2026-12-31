public class Q22 {
    public static void main(String[] args)throws Exception {
        class A {
            void show() {
                System.out.println("Parent");
            }
        }
        class B extends A {
            void show() {
                super.show();
                System.out.println("Child");
            }
        }
        new B().show();
    }
}
