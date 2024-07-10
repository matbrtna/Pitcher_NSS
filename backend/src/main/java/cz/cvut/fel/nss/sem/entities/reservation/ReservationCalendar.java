package cz.cvut.fel.nss.sem.entities.reservation;

import jakarta.persistence.*;

import java.util.List;

@Embeddable
public class ReservationCalendar {
    @OneToMany
    List<Reservation> reservations;
}
