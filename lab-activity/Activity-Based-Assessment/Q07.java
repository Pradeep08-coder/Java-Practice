public class Q07 {
    public static void main(String[] args)throws Exception {
        class C {
            int add(int a,int b) {
                return a+b;
            }
            double add(double a,double b) {
                return a+b;
            }
        }
        C c=new C();
        System.out.println(c.add(2,3)+" "+c.add(2.5,3.5));
    }
}
