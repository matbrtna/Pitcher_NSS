package cz.cvut.fel.nss.sem.entities;

import cz.cvut.fel.nss.sem.entities.users.User;
import jakarta.persistence.*;

@Embeddable
public class Address {
    String  city;
    String street;
    String houseNumber;
    String postalCode;
}
