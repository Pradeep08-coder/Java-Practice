public class Q13 {
    public static void main(String[] args)throws Exception {
        abstract class S {
            abstract int area();
            void info() {
                System.out.println("Shape");
            }
        }
        class C extends S {
            int area() {
                return 25;
            }
        }
        S s=new C();
        s.info();
        System.out.println(s.area());
    }
}
