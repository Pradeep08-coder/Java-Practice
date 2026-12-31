import java.util.*;
public class ReportCardTreeMap {
    public static void main(String[]a) {
        TreeMap<String,Integer>m=new TreeMap<>();
        m.put("Asha",91);
        m.put("Ravi",88);
        m.put("Meena",76);
        m.put("Kavin",82);
        m.put("Meena",95);
        System.out.println(m);
        System.out.println("Topper "+Collections.max(m.entrySet(),Map.Entry.comparingByValue()));
        System.out.println(m.firstKey()+" "+m.lastKey()+" before M="+m.headMap("M"));
    }
}
