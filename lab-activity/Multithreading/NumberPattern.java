public class NumberPattern {
    public static void main(String[]a)throws Exception {
        Thread[] t=new Thread[3];
        for(int k=0;k<3;k++) {
            final int n=k;
            t[k]=new Thread(()-> {
                for(int i=1;i<=5;i++)System.out.println(Thread.currentThread().getName()+": "+(n*10+i));
            },"Seq-"+k);
            t[k].setPriority(k+3);
            t[k].start();
        }
        System.out.println(t[0].isAlive());
        for(Thread x:t)x.join();
    }
}
