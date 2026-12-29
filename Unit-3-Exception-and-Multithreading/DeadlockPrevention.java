public class DeadlockPrevention {
    private static final Object FIRST = new Object();
    private static final Object SECOND = new Object();

    static void useResources(String name) {
        // Both threads acquire locks in the same order.
        synchronized (FIRST) {
            System.out.println(name + " acquired first lock");
            synchronized (SECOND) {
                System.out.println(name + " acquired second lock");
            }
        }
    }

    public static void main(String[] args) {
        Thread t1 = new Thread(() -> useResources("Thread 1"));
        Thread t2 = new Thread(() -> useResources("Thread 2"));
        t1.start();
        t2.start();
    }
}