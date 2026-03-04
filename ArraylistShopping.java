import java.util.ArrayList;

public class ArraylistShopping {
    public static void main(String[] args) {
        ArrayList<String> r=new ArrayList<>();
        r.add("Laptop");
        r.add("Mouse");
        r.add("Keyboard");
        r.add("Monitor");
        r.add("Headphone");
        for(String pn:r){
            System.out.println(pn);
        }
    }
    
}
