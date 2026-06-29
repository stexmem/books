public class Book {
    String title;
    String author;
    String language;
    int pages;
    String genre;
    private static int bookcount = 0;

    public Book(String title, String author, String language, int pages, String genre) {
        this.title = title;
        this.author = author;
        this.language = language;
        this.pages = pages;
        this.genre = genre;
        bookcount++;
    }
    public void printInfo() {
        System.out.println("Title: " + title);
        System.out.println("Author: " + author);
        System.out.println("Language: " +language);
        System.out.println("Pages: " + pages);
        System.out.println("Genre: " + genre);
    }
}


