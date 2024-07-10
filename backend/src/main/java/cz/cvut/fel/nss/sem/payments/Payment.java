package cz.cvut.fel.nss.sem.payments;

import cz.cvut.fel.nss.sem.entities.BankAccount;
import jakarta.persistence.Embeddable;


@Embeddable
public class Payment {
    BankAccount bankAccount;
    PaymentType paymentType;
    Double amount;
    boolean paid;
}
