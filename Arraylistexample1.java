import java.util.ArrayList;
class Arraylistexample1{
    public static void main(String[] args) {
    ArrayList<Integer> names=new ArrayList<>();
    names.add(85);
    names.add(96);
    names.add(32);
    names.add(67);
    names.add(58);
    System.out.println(names);
    int sum=0;
    for(int i=0;i<names.size();i++){
        sum +=(names.get(i)); 
    }
    //for(int mark:names){
    //   System.out.println(mark);
    //}
    //for(int name:names){
    //    sum=sum+name;
    //}
    //double avr=(double)sum/marks.size();
    System.out.println("the average of the marks is:"+sum/names.size());
    }
}