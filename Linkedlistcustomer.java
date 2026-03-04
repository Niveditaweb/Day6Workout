import java.util.LinkedList;
public class Linkedlistcustomer {
    public static void main(String[] args) {
        LinkedList<String> names=new LinkedList<>();
        names.addFirst("XYZ");
        names.addLast("ABC");
        names.addLast("Alice");
        names.addLast("Bob");
        System.out.println(names);
        names.removeFirst();
        System.out.println("After removing the first customer from the list \n"+names);
    }
    
}
