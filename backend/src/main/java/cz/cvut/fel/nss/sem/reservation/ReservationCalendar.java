package cz.cvut.fel.nss.sem.reservation;

import jakarta.persistence.Embeddable;
import jakarta.persistence.Embedded;
import jakarta.persistence.Entity;

import java.util.List;

@Embeddable
public class ReservationCalendar {
    List<Reservation> reservations;
}
