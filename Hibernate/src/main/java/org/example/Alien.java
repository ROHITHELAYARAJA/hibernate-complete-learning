package org.example;

import jakarta.persistence.*;
import org.hibernate.annotations.CacheConcurrencyStrategy;
import org.hibernate.annotations.Cache;

import java.util.ArrayList;
import java.util.Collection;
import java.util.List;

@Entity

/*
| Annotation | Meaning                             |
| ---------- | ----------------------------------- |
| `@Entity`  | This class becomes a database table |
| `@Id`      | This field is the primary key       |

 */
//@Table(name = "alien_table")
@Cacheable
@Cache(usage = CacheConcurrencyStrategy.READ_ONLY)

public class Alien {
    @Id
    private int aid;



    private AlineName aname;

    //    @Column(name = "ailen_colour")
    private String colour;

    public int getAid() {
        return aid;
    }

    public void setAid(int aid) {
        this.aid = aid;
    }

    public AlineName getAname() {
        return aname;
    }

    public void setAname(AlineName aname) {
        this.aname = aname;
    }



    public String getColour() {
        return colour;
    }

    public void setColour(String colour) {
        this.colour = colour;
    }


    @Override
    public String toString() {
        return "Alien{" +
                "aid=" + aid +
                ", aname='" + aname + '\'' +
                ", colour='" + colour + '\'' +
                '}';
    }

//    @OneToMany(mappedBy = "alien")
//    private Collection<Laptop> laps = new ArrayList<>();
//    public Collection<Laptop> getLaps() {
//        return laps;
//    }
//    public void getLaps(Collection<Laptop> laps) {
//        this.laps = laps;
//    }

//    @OneToMany(mappedBy = "alien",fetch = FetchType.EAGER)
//    private Collection<Laptop> laps = new ArrayList<>();
//    public Collection<Laptop> getLaps() {
//        return laps;
//    }
//    public void getLaps(Collection<Laptop> laps) {
//        this.laps = laps;
//    }


}
