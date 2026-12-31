public class ThreadChange {
    public static void main(String[]a) {
        Thread t=new Thread(()->System.out.println(Thread.currentThread().getName()+" "+Thread.currentThread().getPriority()));
        t.setName("Changed");
        t.setPriority(7);
        t.start();
    }
}
