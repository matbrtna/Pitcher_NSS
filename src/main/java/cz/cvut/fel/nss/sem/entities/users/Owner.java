package cz.cvut.fel.nss.sem.entities.users;

import nss.entities.Account;
import nss.entities.Address;
import nss.entities.Fields.SportCenter;

import java.util.ArrayList;
import java.util.List;

public class Owner extends User{
    Account account;

    List<SportCenter> centers;

    public Owner(Integer phoneCode, Integer phoneNumber, String mailAddress, Address address, String name) {
        super(phoneCode, phoneNumber, mailAddress, address, name);
        account = new Account();
        centers = new ArrayList<>();
    }

    public void addSportCenter(SportCenter center) {
        centers.add(center);
    }

}
