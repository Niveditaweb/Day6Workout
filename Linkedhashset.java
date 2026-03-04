import java.util.LinkedHashSet;
public class Linkedhashset {
    public static void main(String[] args) {
        LinkedHashSet<String> lhs=new LinkedHashSet<>();
        lhs.add("Bob");
        lhs.add("Alice");
        lhs.add("Charlie");
        lhs.add("Alice");
        System.out.println(lhs);   
        System.out.println(lhs.contains("Bob"));
        lhs.remove("Bob");
        System.out.println(lhs);   
        System.out.println(lhs.size());
        lhs.clear();
    }
    
}
