public class RunnableExample {
    public static void main(String[]a) {
        Thread t=new Thread(()-> {
            for(int i=1;i<=5;i++)System.out.println(Thread.currentThread().getName()+" "+i);
        },"Runnable");
        t.setPriority(Thread.MIN_PRIORITY);
        t.start();
    }
}
