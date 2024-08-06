package cz.cvut.fel.nss.sem.filters;

import cz.cvut.fel.nss.sem.entities.reservation.Reservation;
import cz.cvut.fel.nss.sem.entities.users.Player;
import cz.cvut.fel.nss.sem.entities.reservation.*;
import cz.cvut.fel.nss.sem.entities.users.User;

public class UserValidationFilter implements Filter<Reservation> {


    @Override
    public Reservation execute(Reservation reservation) {
        Player reservatingUser=reservation.getReservatingPlayer();
        if (reservatingUser!=null) {
            return reservation;
        }
        return null;
    }
}
