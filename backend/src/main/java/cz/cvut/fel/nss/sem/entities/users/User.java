package cz.cvut.fel.nss.sem.entities.users;
import cz.cvut.fel.nss.sem.entities.*;
import jakarta.persistence.*;

import java.util.UUID;

@Entity
abstract public class User {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    UUID id;

    String firstName;
    String lastName;
    String username;
    String password;
    String mailAddress;
    String phoneNumber;
    String phoneCode;
    @OneToOne //TODO tohle nevim proc tu bylo nechapu @Jakub (mappedBy = "user", cascade = CascadeType.REMOVE)
    private Address address;

    public void setId(UUID id) {
        this.id = id;
    }

    public void setFirstName(String firstName) {
        this.firstName = firstName;
    }

    public void setLastName(String lastName) {
        this.lastName = lastName;
    }

    public void setUsername(String username) {
        this.username = username;
    }

    public void setPassword(String password) {
        this.password = password;
    }

    public void setMailAddress(String mailAddress) {
        this.mailAddress = mailAddress;
    }

    public void setPhoneNumber(String phoneNumber) {
        this.phoneNumber = phoneNumber;
    }

    public void setPhoneCode(String phoneCode) {
        this.phoneCode = phoneCode;
    }
}
