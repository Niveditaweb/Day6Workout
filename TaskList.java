import java.util.LinkedList;

public class TaskList {
    public static void main(String[] args) {
        LinkedList<String> tasks = new LinkedList<>();
        tasks.add("Wake up");
        tasks.add("Go to College");
        tasks.add("Complete Assignment");
        tasks.add("Practice Coding");
        tasks.add("Sleep");
        System.out.println("All Tasks: " + tasks);
        System.out.println("First Task: " + tasks.getFirst());
        System.out.println("Last Task: " + tasks.getLast());
    }
}