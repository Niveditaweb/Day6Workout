import java.util.ArrayList;
class Arraylistexample{
    public static void main(String[] args) {
    ArrayList<String> names=new ArrayList<>();
    names.add("10");
    names.add("90");
    names.add("75");
    names.add("61");
    names.add("52");
    System.out.println(names);
    int sum=0;
    for(int i=0;i<names.size();i++){
        sum += Integer.parseInt(names.get(i)); 
    }
    System.out.println("the average of the marks is:"+sum/names.size());
    }
}