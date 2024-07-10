package cz.cvut.fel.nss.sem.reservation;

import cz.cvut.fel.nss.sem.entities.users.*;
import cz.cvut.fel.nss.sem.payments.*;
import cz.cvut.fel.nss.sem.entities.Fields.*;
import jakarta.persistence.*;

import java.time.LocalDate;
import java.util.UUID;

@Entity
public class Reservation {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    UUID id;

    @ManyToOne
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

    public Reservation() {

    }


    public Player getReservatingPlayer() {
        return this.reservatingPlayer;
    }
}
