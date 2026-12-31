public class WaterTankDemo {
    static class Tank {
        int water;
        synchronized void put()throws Exception {
            while(water==2)wait();
            water++;
            System.out.println("Produced "+water);
            notifyAll();
        }
        synchronized void take()throws Exception {
            while(water==0)wait();
            water--;
            System.out.println("Consumed "+water);
            notifyAll();
        }
    }
    public static void main(String[]a) {
        Tank t=new Tank();
        new Thread(()-> {
            try {
                for(int i=0;i<5;i++)t.put();
            }
            catch(Exception e) {
                Thread.currentThread().interrupt();
            }
        }).start();
        new Thread(()-> {
            try {
                for(int i=0;i<5;i++)t.take();
            }
            catch(Exception e) {
                Thread.currentThread().interrupt();
            }
        }).start();
    }
}
