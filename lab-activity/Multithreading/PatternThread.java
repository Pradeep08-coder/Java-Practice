public class PatternThread {
    public static void main(String[]a)throws Exception {
        Thread x=new Thread(()-> {
            for(int i=1;i<=5;i++) {
                System.out.println("A "+i);try {
                    Thread.sleep(100);
                }
                catch(Exception e) {
                }
            }
        });
        Thread y=new Thread(()-> {
            for(int i=5;i>=1;i--)System.out.println("B "+i);
        });
        x.setPriority(8);
        y.setPriority(4);
        x.start();
        y.start();
        System.out.println(x.isAlive());
        x.join();
        y.join();
    }
}
