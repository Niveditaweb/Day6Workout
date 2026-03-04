import java.util.ArrayList;
public class Arraylistsalary {
    public static void main(String[] args) {
        ArrayList<Integer> a=new ArrayList<>();
        a.add(10000);
        a.add(20000);
        a.add(50000);
        a.add(60000);
        System.out.println(a);
        a.set(2,90000);
        System.out.println("after update the salary\n"+a);
    
}
    
}