import java.util.HashSet;
public class Hashset {
    public static void main(String[] args) {
        HashSet<String> lhs=new HashSet<>();
        lhs.add("Alice");
        lhs.add("Bob");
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
