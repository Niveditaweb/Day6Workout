import java.util.HashSet;

public class RemoveDuplicateIDs {
    public static void main(String[] args) {
        HashSet<Integer> studentIDs = new HashSet<>();
        studentIDs.add(101);
        studentIDs.add(102);
        studentIDs.add(103);
        studentIDs.add(104);
        studentIDs.add(102);
        studentIDs.add(103);
        System.out.println("Unique Student IDs:");
            System.out.println(studentIDs);
    }
}