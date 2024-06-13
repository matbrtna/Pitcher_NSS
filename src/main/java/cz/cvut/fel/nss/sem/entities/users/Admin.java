package cz.cvut.fel.nss.sem.entities.users;


import nss.entities.Address;

public class Admin extends User{

    public Admin(Integer phoneCode, Integer phoneNumber, String mailAddress, Address address, String name) {
        super(phoneCode, phoneNumber, mailAddress, address, name);
    }
}
