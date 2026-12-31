public class MessageThread {
    public static void main(String[]a) {
        for(int n=1;n<=2;n++) {
            final int id=n;
            new Thread(()-> {
                try {
                    for(int i=1;i<=5;i++) {
                        System.out.println("Message-"+id+": "+i);Thread.sleep(1000);
                    }
                }
                catch(InterruptedException e) {
                    Thread.currentThread().interrupt();
                }
            },"Messenger-"+id).start();
        }
    }
}
