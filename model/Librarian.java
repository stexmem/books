package model;

import java.util.Date;

public class Librarian extends Person {
    private String employeeId;
    private Date hireDate;

    public Librarian(String name, String surname, String fatherName, Date birthDate, Date deathDate, Address birthPlace, String nationality, String employeeId, Date hireDate) {
        super(name, surname, fatherName, birthDate, deathDate, birthPlace, nationality);
        this.employeeId = employeeId;
        this.hireDate = hireDate;
    }

    public String getEmployeeId() {
        return employeeId;
    }

    public void setEmployeeId(String employeeId) {
        this.employeeId = employeeId;
    }

    public Date getHireDate() {
        return hireDate;
    }

    public void setHireDate(Date hireDate) {
        this.hireDate = hireDate;
    }
}