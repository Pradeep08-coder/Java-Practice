import java.util.*;
public class PlacementScoresTreeSet {
    public static void main(String[]a) {
        TreeSet<Integer>s=new TreeSet<>(Arrays.asList(72,88,65,91,72,75,60));
        System.out.println(s+" desc="+s.descendingSet());
        System.out.println("Lowest "+s.first()+" highest "+s.last()+" >75 "+s.tailSet(76)+" <75 "+s.headSet(75)+" passing "+s.ceiling(50));
    }
}
