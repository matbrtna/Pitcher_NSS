package cz.cvut.fel.nss.sem.entities.users;

import cz.cvut.fel.nss.sem.entities.*;
//TODO nejak tohle vyresit a jak se lisi od usera pac nic nema z toho co ma user

public class UnregisteredUser extends User{

    public UnregisteredUser(String firstName, String lastName, String username, Address address, String mailAddress, Integer phoneNumber, Integer phoneCode) {
        super(firstName, lastName, username, address, mailAddress, phoneNumber, phoneCode);
    }
}
