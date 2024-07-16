package cz.cvut.fel.nss.sem.entities.users;

import cz.cvut.fel.nss.sem.entities.*;
import cz.cvut.fel.nss.sem.entities.Fields.*;
import jakarta.persistence.*;
import lombok.*;

import java.util.ArrayList;
import java.util.List;

@Entity
@DiscriminatorValue("OWNER")
@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
//@Table(name = "owners")
public class Owner extends User{
    @Embedded
    BankAccount bankAccount;

    @OneToMany
    List<SportCenter> centers;

    @Builder
    public Owner(Long id, String firstName, String lastName, String username, String password, Address address, String mailAddress, String phoneNumber, String phoneCode, Address billingAddress) {
        super(id, firstName, lastName, username, password, mailAddress, phoneNumber, phoneCode, address, billingAddress);
        bankAccount = new BankAccount();
        centers = new ArrayList<>();
    }

    public void addSportCenter(SportCenter center) {
        centers.add(center);
    }

}
