package cz.cvut.fel.nss.sem.entities.users;
import nss.entities.Account;
import nss.entities.Address;
import nss.entities.Fields.Field;
import nss.payments.Payment;
import nss.reservation.Reservation;
import nss.reservation.ReservationCalendar;

import java.time.LocalDate;

public class Player extends User {
    Account account;
    ReservationCalendar reservationCalendar;


    public Player(Integer phoneCode, Integer phoneNumber, String mailAddress, Address address, String name) {
        super(phoneCode, phoneNumber, mailAddress, address, name);
    }

    public void createReservation(Field reservatingField, LocalDate time) {
        Payment payment = new Payment();
        Reservation reservation=new Reservation(this,reservatingField,payment, time);
    }
}
