import java.util.*;
public class HostelRoomsHashtable {
    public static void main(String[]a) {
        Hashtable<Integer,String>h=new Hashtable<>();
        h.put(101,"Asha");
        h.putIfAbsent(101,"Ravi");
        h.put(102,"Meena");
        System.out.println(h);
        h.remove(101);
        System.out.println(h);
        try {
            h.put(103,null);
        }
        catch(NullPointerException e) {
            System.out.println("Null values are not allowed");
        }
    }
}
