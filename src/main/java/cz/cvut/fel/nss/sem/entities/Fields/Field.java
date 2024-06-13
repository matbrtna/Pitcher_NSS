package cz.cvut.fel.nss.sem.entities.Fields;

import nss.reservation.ReservationCalendar;

import java.util.List;

public class Field {
    Integer width;
    Integer length;
    List<Rating> ratings;
    ReservationCalendar reservationCalendar;

    public Field(Integer width, Integer length, List<Rating> ratings) {
        this.width = width;
        this.length = length;
        this.ratings = ratings;
        this.reservationCalendar = new ReservationCalendar();
    }
}
