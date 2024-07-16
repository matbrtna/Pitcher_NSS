package cz.cvut.fel.nss.sem.entities.users;

import cz.cvut.fel.nss.sem.entities.*;
import jakarta.persistence.*;
import lombok.*;

//@AllArgsConstructor
@NoArgsConstructor
@DiscriminatorValue("ADMIN")
@Entity
@Getter
@Setter
//@Table(name="admins")
public class Admin extends User{
    @Builder
    public Admin(Long id, String firstName, String lastName, String username, String password, String mailAddress, String phoneNumber, String phoneCode, Address address, Address billingAddress) {
        super(id, firstName, lastName, username, password, mailAddress, phoneNumber, phoneCode, address, billingAddress);
    }



}
