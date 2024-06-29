package cz.cvut.fel.nss.sem.entities;

import cz.cvut.fel.nss.sem.entities.users.User;
import jakarta.persistence.*;

@Entity
public class Address {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @OneToOne(mappedBy = "address", cascade = CascadeType.REMOVE)
    private User user;

    String  city;
    String street;
    String houseNumber;
    String postalCode;
}
