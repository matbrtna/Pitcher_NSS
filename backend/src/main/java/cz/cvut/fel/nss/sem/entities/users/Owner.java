package cz.cvut.fel.nss.sem.entities.users;

import cz.cvut.fel.nss.sem.entities.*;
import cz.cvut.fel.nss.sem.entities.Fields.*;
import jakarta.persistence.Embedded;
import jakarta.persistence.Entity;
import jakarta.persistence.OneToMany;
import jakarta.persistence.Table;

import java.util.ArrayList;
import java.util.List;

@Entity
@Table(name = "owner")
public class Owner extends User{
    @Embedded
    BankAccount bankAccount;

    @OneToMany
    List<SportCenter> centers;

    public Owner(String firstName, String lastName, String username, Address address, String mailAddress, Integer phoneNumber, Integer phoneCode) {
        bankAccount = new BankAccount();
        centers = new ArrayList<>();
    }

    public Owner() {

    }


    public void addSportCenter(SportCenter center) {
        centers.add(center);
    }

}
