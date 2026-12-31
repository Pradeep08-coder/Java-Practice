public class Q04 {
    public static void main(String[] args)throws Exception {
        class P {
            protected int x=10;
        }
        class C extends P {
            void show() {
                System.out.println(x);
            }
        }
        new C().show();
    }
}
