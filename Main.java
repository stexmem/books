import java.util.HashMap;
import java.util.Scanner;

public class Main {

    public static void addBook(HashMap<String, Book> library, String title, String author, String language, int pages, String genre) {
        Book book = new Book(title, author, language, pages, genre);
        library.put(title, book);
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        HashMap<String, Book> library = new HashMap<>();

        addBook(library, "1984", "George Orwell", "English", 300, "Dystopia");
        addBook(library, "Animal Farm", "George Orwell", "English", 112, "Political satire");
        addBook(library, "Crime and Punishment", "Fyodor Dostoevsky", "Russian", 671, "Psychological fiction");
        addBook(library, "The Metamorphosis", "Franz Kafka", "German", 70, "Absurdist fiction");
        addBook(library, "The Stranger", "Albert Camus", "French", 123, "Philosophical fiction");

        System.out.println("Enter book title:");
        String bookName = scanner.nextLine();

        Book foundBook = library.get(bookName);

        if (foundBook != null) {
            System.out.println("Book found:");
            foundBook.printInfo();
        } else {
            System.out.println("Book not found.");
        }

        scanner.close();
    }
}