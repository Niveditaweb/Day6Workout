import java.util.LinkedList;
public class Linkedlisthospital {
    public static void main(String[] args) {
        LinkedList<String> names=new LinkedList<>();
        names.addFirst("XYZ");
        names.addLast("ABC");
        names.addLast("Alice");
        names.addLast("Bob");
        System.out.println(names);
        names.addFirst("MNO");
        System.out.println("After adding emergency patient at the first to the list \n"+names);
    }
    
}
