package cz.cvut.fel.nss.sem.entities.users;
import cz.cvut.fel.nss.sem.entities.*;
import jakarta.persistence.*;

import java.util.UUID;

@MappedSuperclass
abstract public class User {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
//    @Column(unique = true, nullable = false)
    Long user_id;

    @Column(columnDefinition = "VARCHAR(50)", name = "first_name")
    String firstName;

    @Column(columnDefinition = "VARCHAR(50)", name = "last_name")
    String lastName;

    @Column(columnDefinition = "VARCHAR(100)", name = "username")
    String username;

    @Column(columnDefinition = "VARCHAR(255)", name = "password")
    String password;

    @Column(columnDefinition = "VARCHAR(255)", name = "email")
    String mailAddress;

    @Column(columnDefinition = "VARCHAR(9)", name = "phone_number")
    String phoneNumber;

    @Column(columnDefinition = "VARCHAR(4)", name = "phone_code")
    String phoneCode;

    @Embedded
    @AttributeOverrides({
            @AttributeOverride(name = "street", column = @Column(name = "user_street")),
            @AttributeOverride(name = "houseNumber", column = @Column(name = "user_house_number")),
            @AttributeOverride(name = "city", column = @Column(name = "user_city")),
            @AttributeOverride(name = "postalCode", column = @Column(name = "user_postal_code"))
    })
    private Address address;

    public void setId(Long id) {
        this.user_id = id;
    }

    public void setFirstName(String firstName) {
        this.firstName = firstName;
    }

    public void setLastName(String lastName) {
        this.lastName = lastName;
    }

    public void setUsername(String username) {
        this.username = username;
    }

    public void setPassword(String password) {
        this.password = password;
    }

    public void setMailAddress(String mailAddress) {
        this.mailAddress = mailAddress;
    }

    public void setPhoneNumber(String phoneNumber) {
        this.phoneNumber = phoneNumber;
    }

    public void setPhoneCode(String phoneCode) {
        this.phoneCode = phoneCode;
    }
}
