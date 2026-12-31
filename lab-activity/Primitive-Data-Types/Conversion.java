public class Conversion {
    public static void main(String[] args)throws Exception {
        byte b=10;
        int i=b;
        float f=i;
        double d=f;
        int n=(int)d;
        char c=(char)i;
        System.out.println(i+" "+f+" "+d+" "+n+" "+c);
    }
}
