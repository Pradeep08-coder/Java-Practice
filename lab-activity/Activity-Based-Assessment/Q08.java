public class Q08 {
    public static void main(String[] args)throws Exception {
        class A {
            void show() {
                System.out.println("Parent");
            }
        }
        class B extends A {
        }
        A ref=new B();
        ref.show();
    }
}
