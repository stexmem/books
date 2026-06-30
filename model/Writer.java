package model;

import java.util.Date;

public class Writer extends Person {
    private Integer worksNumber;
    private String penName;

    public Writer(String name, String surname, String fatherName, Date birthDate, Date deathDate, Address birthPlace, String nationality, Integer worksNumber, String penName) {
        super(name, surname, fatherName, birthDate, deathDate, birthPlace, nationality);
        this.worksNumber = worksNumber;
        this.penName = penName;
    }

    public Integer getWorksNumber() {
        return worksNumber;
    }

    public void setWorksNumber(Integer worksNumber) {
        this.worksNumber = worksNumber;
    }

    public String getPenName() {
        return penName;
    }

    public void setPenName(String penName) {
        this.penName = penName;
    }
}