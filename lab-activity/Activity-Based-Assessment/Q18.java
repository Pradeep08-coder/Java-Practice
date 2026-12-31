public class Q18 {
    public static void main(String[] args)throws Exception {
        class C {
            void show(int x) {
                System.out.println(x);
            }
            void show(String s) {
                System.out.println(s);
            }
        }
        C c=new C();
        c.show(4);
        c.show("overload");
    }
}
