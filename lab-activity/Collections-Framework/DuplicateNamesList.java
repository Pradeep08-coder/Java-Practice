import java.util.*;
public class DuplicateNamesList {
    public static void main(String[]a) {
        List<String>n=Arrays.asList("Asha","Ravi","Asha","Meena","Ravi");
        Set<String>s=new HashSet<>(),d=new LinkedHashSet<>();
        for(String x:n)if(!s.add(x))d.add(x);
        System.out.println("Duplicates "+d);
        System.out.println("Unique "+new ArrayList<>(new LinkedHashSet<>(n)));
    }
}
