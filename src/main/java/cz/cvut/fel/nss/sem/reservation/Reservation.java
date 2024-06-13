package cz.cvut.fel.nss.sem.reservation;

import nss.entities.Fields.Field;
import nss.payments.Payment;
import nss.entities.users.Player;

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
}
