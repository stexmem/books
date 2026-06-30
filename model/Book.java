package model;

public class Book {
    private String title;
    private BookType bookType;
    private Writer author;
    private Integer pages;
    private Genre genre;
    private String language;
    private Librarian assignedLibrarian;

    public Book(String title, BookType bookType, Writer author, Integer pages, Genre genre, String language, Librarian assignedLibrarian) {
        this.title = title;
        this.bookType = bookType;
        this.author = author;
        this.pages = pages;
        this.genre = genre;
        this.language = language;
        this.assignedLibrarian = assignedLibrarian;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public BookType getBookType() {
        return bookType;
    }

    public void setBookType(BookType bookType) {
        this.bookType = bookType;
    }

    public Writer getAuthor() {
        return author;
    }

    public void setAuthor(Writer author) {
        this.author = author;
    }

    public Integer getPages() {
        return pages;
    }

    public void setPages(Integer pages) {
        this.pages = pages;
    }

    public Genre getGenre() {
        return genre;
    }

    public void setGenre(Genre genre) {
        this.genre = genre;
    }

    public String getLanguage() {
        return language;
    }

    public void setLanguage(String language) {
        this.language = language;
    }

    public Librarian getAssignedLibrarian() {
        return assignedLibrarian;
    }

    public void setAssignedLibrarian(Librarian assignedLibrarian) {
        this.assignedLibrarian = assignedLibrarian;
    }
}