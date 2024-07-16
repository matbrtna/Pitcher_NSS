package cz.cvut.fel.nss.sem.entities;

import jakarta.persistence.*;

@Embeddable
public class BankAccount {
    Integer number;
    Integer codeOfBank;
}
