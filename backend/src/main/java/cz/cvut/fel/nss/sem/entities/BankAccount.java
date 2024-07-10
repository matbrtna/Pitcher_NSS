package cz.cvut.fel.nss.sem.entities;

import jakarta.persistence.Embeddable;
import jakarta.persistence.Embedded;

@Embeddable
public class BankAccount {
    @Embedded
    Address address;

    Integer number;
    Integer codeOfBank;
}
