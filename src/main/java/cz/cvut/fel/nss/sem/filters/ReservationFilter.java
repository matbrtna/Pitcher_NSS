package cz.cvut.fel.nss.sem.filters;

import nss.reservation.Reservation;

public interface ReservationFilter{
    Reservation execute(Reservation reservation);

}