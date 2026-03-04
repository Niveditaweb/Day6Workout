import java.util.LinkedList;

public class RemoveLastTask {
    public static void main(String[] args) {
        LinkedList<String> tasks = new LinkedList<>();
        tasks.add("Wake up");
        tasks.add("Go to College");
        tasks.add("Complete Assignment");
        tasks.add("Practice Coding");
        tasks.add("Sleep");
        System.out.println("Task List Before Removing: \n" + tasks);
        tasks.removeLast();
        System.out.println("Task List After Removing:\n " + tasks);
    }
}