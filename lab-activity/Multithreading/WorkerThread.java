public class WorkerThread extends Thread {
    public void run() {
        for(int i=1;i<=5;i++)System.out.println(getName()+" "+getPriority()+" "+i);
    }
    public static void main(String[]a) {
        WorkerThread t=new WorkerThread();
        t.setName("Worker-1");
        t.setPriority(MAX_PRIORITY);
        t.start();
    }
}
