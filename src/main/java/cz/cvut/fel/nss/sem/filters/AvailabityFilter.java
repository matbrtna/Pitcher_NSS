package cz.cvut.fel.nss.sem.filters;

import cz.cvut.fel.nss.sem.reservation.Reservation;

public class AvailabityFilter implements Filter<Reservation> {
    @Override
    public boolean applyFilter(Reservation reservation) {
        return false;
    }

}