import java.io.*;
public class CopyFileWithStatistics {
    public static void main(String[]a) {
        int ch=0,w=0,l=0;
        try(BufferedReader r=new BufferedReader(new FileReader("source.txt"));BufferedWriter b=new BufferedWriter(new FileWriter("destination.txt"))) {
            String s;
            while((s=r.readLine())!=null) {
                l++;
                ch+=s.length();
                if(!s.trim().isEmpty())w+=s.trim().split("\\s+").length;
                b.write(s);
                b.newLine();
            }
            System.out.println("Characters="+ch+" Words="+w+" Lines="+l);
        }
        catch(IOException e) {
            System.err.println(e.getMessage());
        }
    }
}
