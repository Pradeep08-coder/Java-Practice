public class Q25 {
    public static void main(String[] args)throws Exception {
        abstract class A {
            abstract void run();
        }
        class B extends A {
            void run() {
                System.out.println("Concrete subclass");
            }
        }
        A a=new B();
        a.run();
    }
}
