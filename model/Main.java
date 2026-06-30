package model;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Library library = new Library();

        // tut infa
        Address address = new Address("UK", "England", "London", "Westminster", "Baker St", "NW1");

        Writer orwell = new Writer("Eric", "Blair", "Richard", null, null, address, "British", 6, "George Orwell");
        Librarian librarian1 = new Librarian("Anna", "Smith", "John", null, null, address, "British", "EMP001", null);

        Book book1 = new Book("1984", BookType.NOVEL, orwell, 328, Genre.SCIENCE_FICTION, "English", librarian1);
        Book book2 = new Book("Animal Farm", BookType.NOVEL, orwell, 112, Genre.SCIENCE_FICTION, "English", librarian1);

        library.addBook(book1);
        library.addBook(book2);

        Reader reader1 = new Reader("Alyosha", "Idk", "Amil", null, null, address, "Azeri", null, "0001");
        library.addReader(reader1);
        // tut konec infi

        Scanner scanner = new Scanner(System.in);

        System.out.print("Enter your membership ID: ");
        String id = scanner.nextLine();

        Reader reader = library.findReaderById(id);
        if (reader == null) {
            System.out.println("Reader not found.");
            return;
        }

        System.out.println("Welcome, " + reader.getName() + "!");

        System.out.print("Enter book title: ");
        String title = scanner.nextLine();

        Book book = library.findBookByTitle(title);
        if (book == null) {
            System.out.println("Book not found.");
        } else {
            System.out.println("Title: " + book.getTitle());
            System.out.println("Author: " + book.getAuthor().getName() + " " + book.getAuthor().getSurname());
            System.out.println("Genre: " + book.getGenre());
            System.out.println("Type: " + book.getBookType());
            System.out.println("Pages: " + book.getPages());
            System.out.println("Language: " + book.getLanguage());
            System.out.println("Ask for: " + book.getAssignedLibrarian().getName() + " " + book.getAssignedLibrarian().getSurname()
                    + " (ID: " + book.getAssignedLibrarian().getEmployeeId() + ")");
        }

        scanner.close();
    }
}