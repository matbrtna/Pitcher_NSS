package cz.cvut.fel.nss.sem.entities.users;

import cz.cvut.fel.nss.sem.entities.*;

public class Admin extends User{
    public Admin(String firstName, String lastName, String username, Address address, String mailAddress, Integer phoneNumber, Integer phoneCode) {
        super(firstName, lastName, username, address, mailAddress, phoneNumber, phoneCode);
    }
}
