package cz.cvut.fel.nss.sem.entities.users;

import cz.cvut.fel.nss.sem.entities.*;
import cz.cvut.fel.nss.sem.entities.Fields.*;
import cz.cvut.fel.nss.sem.entities.reservation.Reservation;
import cz.cvut.fel.nss.sem.entities.reservation.ReservationCalendar;
import cz.cvut.fel.nss.sem.payments.Payment;
import jakarta.persistence.Embedded;
import jakarta.persistence.Entity;
import jakarta.persistence.Table;

import java.time.LocalDateTime;

@Entity
@Table(name="players")
public class Player extends User {
    @Embedded
    private BankAccount bankAccount;

    @Embedded
    private ReservationCalendar reservationCalendar;

    public Player(String firstName, String lastName, String username, Address address, String mailAddress, Integer phoneNumber, Integer phoneCode) {
        this.bankAccount = new BankAccount(); // Předpokládáme, že BankAccount má vhodný konstruktor
        this.reservationCalendar = new ReservationCalendar();
    }

    public Player(){}

    public void createReservation(Field reservingField, LocalDateTime start, LocalDateTime end) {
        Payment payment = new Payment();
        Reservation reservation = new Reservation(this, reservingField, payment, start, end);
        // TODO: Potřebujete uložit rezervaci do databáze
    }

    public ReservationCalendar getReservationCalendar() {
        return reservationCalendar;
    }

    public boolean isLogged(){
        // Implementujte logiku pro ověření, zda je uživatel přihlášen
        return false; // Příklad hodnoty, implementujte skutečnou logiku
    }
}
