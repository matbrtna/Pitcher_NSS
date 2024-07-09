package cz.cvut.fel.nss.sem.entities.Fields;

import cz.cvut.fel.nss.sem.reservation.*;
import jakarta.persistence.*;

import java.util.*;
@Entity
//@Table(name = "field")
public class Field {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    UUID id;
    Integer width;
    Integer length;
    List<Rating> ratings;
    ReservationCalendar reservationCalendar;
    SportCenter sportCenter;

    public Field(Integer width, Integer length, List<Rating> ratings) {
        this.width = width;
        this.length = length;
        this.ratings = ratings;
        this.reservationCalendar = new ReservationCalendar();
    }

}
