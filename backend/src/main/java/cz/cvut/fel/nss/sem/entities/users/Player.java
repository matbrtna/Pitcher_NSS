package cz.cvut.fel.nss.sem.entities.users;

import cz.cvut.fel.nss.sem.entities.*;
import cz.cvut.fel.nss.sem.entities.Fields.*;
import cz.cvut.fel.nss.sem.entities.reservation.Reservation;
import cz.cvut.fel.nss.sem.entities.reservation.ReservationCalendar;
import cz.cvut.fel.nss.sem.entities.payments.Payment;
import jakarta.persistence.DiscriminatorValue;
import jakarta.persistence.Embedded;
import jakarta.persistence.Entity;
import lombok.*;

import java.time.LocalDateTime;

@Entity
@DiscriminatorValue("PLAYER")
@Builder
@Getter
@NoArgsConstructor
@Setter
@AllArgsConstructor
//@Table(name="players")
public class Player extends User {
    @Embedded
    private BankAccount bankAccount;


    @Embedded
    private ReservationCalendar reservationCalendar;

    public Player(Long id, String firstName, String lastName, String username, String password, Address address, String mailAddress, String phoneNumber, String phoneCode, Address billingAddress) {
        super(id, firstName, lastName, username, password, mailAddress, phoneNumber, phoneCode, address, billingAddress);
        this.bankAccount = new BankAccount(); // Předpokládáme, že BankAccount má vhodný konstruktor
        this.reservationCalendar = new ReservationCalendar();
    }


    public void createReservation(Field reservingField, LocalDateTime start, LocalDateTime end) {
        Payment payment = new Payment();
        Reservation reservation = new Reservation(this, reservingField, payment, start, end);
        // TODO: Potřebujete uložit rezervaci do databáze
    }

    public boolean isLogged(){
        // Implementujte logiku pro ověření, zda je uživatel přihlášen
        return false; // Příklad hodnoty, implementujte skutečnou logiku
    }
}
