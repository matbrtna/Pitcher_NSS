package cz.cvut.fel.nss.sem.entities.users;

import cz.cvut.fel.nss.sem.entities.*;
import cz.cvut.fel.nss.sem.entities.Fields.*;
import java.util.ArrayList;
import java.util.List;

public class Owner extends User{
    Account account;

    List<SportCenter> centers;



    public Owner(String firstName, String lastName, String username, Address address, String mailAddress, Integer phoneNumber, Integer phoneCode) {
        super(firstName, lastName, username, address, mailAddress, phoneNumber, phoneCode);
        account = new Account();
        centers = new ArrayList<>();
    }


    public void addSportCenter(SportCenter center) {
        centers.add(center);
    }

}
