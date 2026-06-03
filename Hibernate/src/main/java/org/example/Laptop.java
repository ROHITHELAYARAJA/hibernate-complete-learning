package org.example;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.ManyToMany;
import jakarta.persistence.ManyToOne;

import java.util.ArrayList;
import java.util.List;

@Entity
public class Laptop {
    @Id
    private int lid;

    public String getLname() {
        return lname;
    }

    public void setLname(String lname) {
        this.lname = lname;
    }

    private String lname;

    public int getLid() {
        return lid;
    }

    public void setLid(int lid) {
        this.lid = lid;
    }
//    @ManyToOne
//    private Student student;
//    public Student getStudent() {
//        return student;
//    }
//    public void setStudent(Student student) {
//        this.student = student;
//    }

//    @ManyToMany
//    private List<Student> student = new ArrayList<>();
//    public List<Student> getStudent() {
//        return student;
//    }
//    public void setStudent(List<Student> student) {
//        this.student = student;
//    }

    @ManyToOne
    private Alien alien;

    private int price;
    public int getPrice() {
        return price;
    }

    @Override
    public String toString() {
        return "Laptop{" +
                "lid=" + lid +
                ", lname='" + lname + '\'' +
                ", alien=" + alien +
                ", price=" + price +
                '}';
    }

    public void setPrice(int price) {
        this.price = price;
    }
}
