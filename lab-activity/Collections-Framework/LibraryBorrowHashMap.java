import java.util.*;
public class LibraryBorrowHashMap {
    public static void main(String[]a) {
        String[]r= {
            "DBMS","Java","Java","OS","DBMS","Java"
        };
        Map<String,Integer>m=new HashMap<>();
        for(String x:r)m.merge(x,1,Integer::sum);
        System.out.println(m);
        System.out.println("Popular "+Collections.max(m.entrySet(),Map.Entry.comparingByValue()));
        System.out.println("DBMS present "+m.containsKey("DBMS"));
    }
}
