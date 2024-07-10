package cz.cvut.fel.nss.sem.entities.users;

import cz.cvut.fel.nss.sem.entities.*;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity
@Table(name="admins")
public class Admin extends User{

    public Admin(String firstName, String lastName, String username, Address address, String mailAddress, Integer phoneNumber, Integer phoneCode) {
    }

    public Admin() {}
}
