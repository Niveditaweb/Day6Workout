import java.util.LinkedHashSet;

public class BookTitles {
    public static void main(String[] args) {
        LinkedHashSet<String> books = new LinkedHashSet<>();
        books.add("Java Programming");
        books.add("Data Structures");
        books.add("Operating Systems");
        books.add("Computer Networks");
        books.add("Java Programming");
        System.out.println("Book Titles in Insertion Order:\n"+books);
    }
}