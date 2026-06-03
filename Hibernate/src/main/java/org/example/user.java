package org.example;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity
@Table(name="user")
public class user {
    @Id
    private int rollno;

    public int getRollno() {
        return rollno;
    }

    public int getMark() {
        return mark;
    }

    public void setMark(int mark) {
        this.mark = mark;
    }



    public void setRollno(int rollno) {
        this.rollno = rollno;
    }

    public String getUsername() {
        return username;
    }

    public void setUsername(String username) {
        this.username = username;
    }

    private String username;
    private int mark;

    @Override
    public String toString() {
        return "user{" +
                "rollno=" + rollno +
                ", username='" + username + '\'' +
                ", mark=" + mark +
                '}';
    }

}
