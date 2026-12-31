import java.util.*;
public class EventEntryHashSet {
    public static void main(String[]a) {
        List<String>scans=Arrays.asList("S1","S2","S1","S3");
        Set<String>vis=new HashSet<>(scans),x=new HashSet<>(Arrays.asList("A","B","C")),y=new HashSet<>(Arrays.asList("B","C","D"));
        System.out.println("Unique "+vis.size()+" duplicate scans "+(scans.size()-vis.size()));
        Set<String>u=new HashSet<>(x);
        u.addAll(y);
        x.retainAll(y);
        System.out.println("Intersection "+x+" union "+u);
    }
}
