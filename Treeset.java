import java.util.TreeSet;
public class Treeset {
    public static void main(String[] args) {
        TreeSet<String> lhs=new TreeSet<>();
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
