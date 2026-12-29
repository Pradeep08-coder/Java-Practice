class PriorityTask extends Thread {
    PriorityTask(String name) {
        super(name);
    }

    public void run() {
        System.out.println(getName() + " priority = " + getPriority());
    }
}

public class ThreadPriority {
    public static void main(String[] args) {
        PriorityTask low = new PriorityTask("Low priority");
        PriorityTask normal = new PriorityTask("Normal priority");
        PriorityTask high = new PriorityTask("High priority");

        low.setPriority(Thread.MIN_PRIORITY);
        normal.setPriority(Thread.NORM_PRIORITY);
        high.setPriority(Thread.MAX_PRIORITY);

        low.start();
        normal.start();
        high.start();
    }
}