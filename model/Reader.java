package model;

import java.util.Date;
import java.util.List;

public class Reader extends Person {
    private List<Book> borrowedBooks;
    private String membershipId;

    public Reader(String name, String surname, String fatherName, Date birthDate, Date deathDate, Address birthPlace, String nationality, List<Book> borrowedBooks, String membershipId) {
        super(name, surname, fatherName, birthDate, deathDate, birthPlace, nationality);
        this.borrowedBooks = borrowedBooks;
        this.membershipId = membershipId;
    }

    public List<Book> getBorrowedBooks() {
        return borrowedBooks;
    }

    public void setBorrowedBooks(List<Book> borrowedBooks) {
        this.borrowedBooks = borrowedBooks;
    }

    public String getMembershipId() {
        return membershipId;
    }

    public void setMembershipId(String membershipId) {
        this.membershipId = membershipId;
    }
}