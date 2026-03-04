import java.util.ArrayList;
class Collection{
    public static void main(String[] args) {
    ArrayList<String> names=new ArrayList<>();
    names.add("Alice");
    names.add("bob");
    names.add("Charlie");
    names.add(2,"abc");
    System.out.println(names);
     System.out.println(names.get(3));
     names.set(3,"xyz");
     System.out.println(names);
    names.remove(2);
    System.out.println(names);
    System.out.println(names.size());
    names.clear();
    System.out.println(names);
    }
}