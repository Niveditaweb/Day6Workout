import java.util.ArrayList;

public class Arraylistorder {
    public static void main(String[] args) {
        ArrayList<String> o=new ArrayList<>();
        o.add("Order101");
        o.add("Order102");
        o.add("Order103");
        o.add("Order104");
        o.add("Order105");
        System.out.println(o);
        o.remove("Order102");
        System.out.println("After removing order \n"+o);
    }
    
}
