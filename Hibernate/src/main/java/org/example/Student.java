package org.example;

import jakarta.persistence.*;

import java.util.ArrayList;
import java.util.List;

@Entity
public class Student
{
    @Id
    private int rollno;
    private String name;

    public String getName() {
        return name;
    }

    public int getMark() {
        return mark;
    }

    public void setMark(int mark) {
        this.mark = mark;
    }

    public void setName(String name) {
        this.name = name;
    }

    private int mark;

    public int getRollno() {
        return rollno;
    }



    public void setRollno(int rollno) {
        this.rollno = rollno;
    }
//    @OneToOne
//    private Laptop laptop;
//    public Laptop getLaptop() {
//        return laptop;
//    }
//    public void setLaptop(Laptop laptop) {
//        this.laptop = laptop;
//    }
//
//    @OneToMany(mappedBy = "student")
//    private List<Laptop> laptops =  new ArrayList<>();
//    public List<Laptop> getLaptops() {
//        return laptops;
//    }
//    public void setLaptops(List<Laptop> laptops) {
//        this.laptops = laptops;
//    }

    @ManyToMany(mappedBy = "student")
    private List<Laptop> laptops =  new ArrayList<>();
    public List<Laptop> getLaptops() {
        return laptops;
    }
    public void setLaptops(List<Laptop> laptops) {
        this.laptops = laptops;
    }


    @Override
    public String toString() {
        return "Student{" +
                "rollno=" + rollno +
                ", name='" + name + '\'' +
                ", mark='" + mark + '\'' +
                '}';
    }
}
