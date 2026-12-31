import java.io.*;
public class FileWordCharacterAnalyzer {
    public static void main(String[]a) {
        int ch=0,wc=0,ln=0,v=0;
        try(BufferedReader r=new BufferedReader(new FileReader("sample.txt"))) {
            String s;
            while((s=r.readLine())!=null) {
                ln++;
                ch+=s.length();
                if(!s.trim().isEmpty())wc+=s.trim().split("\\s+").length;
                for(char c:s.toLowerCase().toCharArray())if("aeiou".indexOf(c)>=0)v++;
            }
            try(BufferedWriter b=new BufferedWriter(new FileWriter("analysis.txt"))) {
                b.write("Characters="+ch+" Words="+wc+" Lines="+ln+" Vowels="+v);
            }
            System.out.println("Characters="+ch+" Words="+wc+" Lines="+ln+" Vowels="+v);
        }
        catch(IOException e) {
            System.err.println(e.getMessage());
        }
    }
}
