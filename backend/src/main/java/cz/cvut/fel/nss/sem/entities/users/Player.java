package cz.cvut.fel.nss.sem.entities.users;

import cz.cvut.fel.nss.sem.entities.*;
import cz.cvut.fel.nss.sem.entities.Fields.*;
import cz.cvut.fel.nss.sem.payments.Payment;
import cz.cvut.fel.nss.sem.reservation.*;

import javax.swing.plaf.PanelUI;
import java.time.LocalDate;

public class Player extends User {
    private Account account;
    private ReservationCalendar reservationCalendar;

    public Player(String firstName, String lastName, String username, Address address, String mailAddress, Integer phoneNumber, Integer phoneCode) {
        super(firstName, lastName, username, address, mailAddress, phoneNumber, phoneCode);
    }


    public void createReservation(Field reservatingField, LocalDate time) {
        Payment payment = new Payment();
        Reservation reservation=new Reservation(this,reservatingField,payment, time);
    }

    public ReservationCalendar getReservationCalendar() {
        return reservationCalendar;
    }

    public boolean isLogged(){
        return true; //TODO implementovat funkci
    }
}
