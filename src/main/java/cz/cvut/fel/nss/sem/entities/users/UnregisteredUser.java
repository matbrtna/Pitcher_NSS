package cz.cvut.fel.nss.sem.entities.users;

import nss.entities.Address;
//TODO nejak tohle vyresit a jak se lisi od usera pac nic nema z toho co ma user

public class UnregisteredUser extends User{
    public UnregisteredUser(Integer phoneCode, Integer phoneNumber, String mailAddress, Address address, String name) {
        super(phoneCode, phoneNumber, mailAddress, address, name);
    }
}
