public class CharOp {
    public static void main(String[] args)throws Exception {
        java.util.Scanner s=new java.util.Scanner(System.in);
        System.out.print("Character: ");
        char c=s.next().charAt(0);
        System.out.println("Unicode="+(int)c+", plus five="+(char)(c+5));
    }
}
