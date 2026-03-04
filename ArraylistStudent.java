import java.util.ArrayList;
public class ArraylistStudent {
    public static void main(String[] args) {
        ArrayList<String> a=new ArrayList<>();
        a.add("Rahul");
        a.add("Alice");
        a.add("Bob");
        a.add("Meera");
        if(a.contains("Rahul")){
            System.out.println("the Rahul name is exists");
        }
        else{
        System.out.println("the Rahul name is not exists");
    }
}
    
}
