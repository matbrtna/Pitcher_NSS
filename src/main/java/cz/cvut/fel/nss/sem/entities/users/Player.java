package cz.cvut.fel.nss.sem.entities.users;

import cz.cvut.fel.nss.sem.entities.*;
import cz.cvut.fel.nss.sem.entities.Fields.*;
import cz.cvut.fel.nss.sem.payments.Payment;
import cz.cvut.fel.nss.sem.reservation.*;

import java.time.LocalDate;

public class Player extends User {
    Account account;
    ReservationCalendar reservationCalendar;

    public Player(String firstName, String lastName, String username, Address address, String mailAddress, Integer phoneNumber, Integer phoneCode) {
        super(firstName, lastName, username, address, mailAddress, phoneNumber, phoneCode);
    }


    public void createReservation(Field reservatingField, LocalDate time) {
        Payment payment = new Payment();
        Reservation reservation=new Reservation(this,reservatingField,payment, time);
    }
}
