public class Q02 {
    public static void main(String[] args)throws Exception {
        class S {
            String name;
            S(String name) {
                this.name=name;
            }
        }
        S s=new S("Anu");
        System.out.println(s.name);
    }
}
