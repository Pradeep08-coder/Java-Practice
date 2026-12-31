public class Q21 {
    public static void main(String[] args)throws Exception {
        class A {
            void sound() {
                System.out.println("Animal");
            }
        }
        class B extends A {
            void sound() {
                System.out.println("Dog");
            }
        }
        A a=new B();
        a.sound();
    }
}
