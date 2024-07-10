package cz.cvut.fel.nss.sem.entities.Fields;

import cz.cvut.fel.nss.sem.reservation.*;
import jakarta.persistence.*;

import java.util.*;

@Entity
@Table(name = "field")
public class Field {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    Long id;
    Integer width;
    Integer length;

    @OneToMany(mappedBy = "field", cascade = CascadeType.ALL)
    private List<Rating> ratings;
    @Embedded
    ReservationCalendar reservationCalendar;

    SportCenter sportCenter;

    public Field() {} //todo tohle nevim jestli tu ma byt ale rvalo to

    public Field(Integer width, Integer length, List<Rating> ratings) {
        this.width = width;
        this.length = length;
        this.ratings = ratings;
        this.reservationCalendar = new ReservationCalendar();
    }

}
