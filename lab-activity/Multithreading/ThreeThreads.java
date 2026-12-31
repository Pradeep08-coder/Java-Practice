public class ThreeThreads {
    public static void main(String[]a) {
        for(int i=1;i<=3;i++) {
            final int n=i;
            Thread t=new Thread(()->System.out.println(Thread.currentThread().getName()+" priority "+Thread.currentThread().getPriority()),"Thread-"+n);
            t.setPriority(i*3);
            t.start();
        }
    }
}
