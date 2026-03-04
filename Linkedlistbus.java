import java.util.LinkedList;
public class Linkedlistbus {
    public static void main(String[] args) {
        LinkedList<String> names=new LinkedList<>();
        names.addFirst("XYZ");
        names.addLast("ABC");
        names.addLast("Alice");
        names.addLast("Bob");
        System.out.println(names);
        names.addFirst("FGH");
        System.out.println("After adding people at beginning \n"+names);
        names.addLast("fykh");
        System.out.println("After adding people at end\n"+names);
    }
    
}
