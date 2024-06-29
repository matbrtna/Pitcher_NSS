package cz.cvut.fel.nss.sem.reservation;

import cz.cvut.fel.nss.sem.entities.users.*;
import cz.cvut.fel.nss.sem.payments.*;
import cz.cvut.fel.nss.sem.entities.Fields.*;
import java.time.LocalDate;

public class Reservation {
    Player reservatingPlayer;
    Field reservatedField;
    Payment payment;
    LocalDate date;

    public Reservation(Player player, Field reservatedField, Payment payment, LocalDate date) {
        this.reservatingPlayer = player;
        this.reservatedField = reservatedField;
        this.payment = payment;
        this.date = date;
    }



    public Player getReservatingPlayer() {
        return this.reservatingPlayer;
    }
}
