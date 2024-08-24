package cz.cvut.fel.nss.sem.entities.users;
import com.fasterxml.jackson.annotation.JsonIgnore;
import cz.cvut.fel.nss.sem.DTO.UserDTO;
import cz.cvut.fel.nss.sem.entities.*;
import cz.cvut.fel.nss.sem.entities.reservation.Reservation;
import cz.cvut.fel.nss.sem.utilities.CustomGrantedAuthority;
import jakarta.persistence.*;
import lombok.*;
import org.springframework.security.core.GrantedAuthority;

import java.io.Serializable;
import java.util.Collection;


//@MappedSuperclass
@Entity
@NoArgsConstructor
@AllArgsConstructor
@Inheritance(strategy = InheritanceType.SINGLE_TABLE)
@DiscriminatorColumn(name = "user_type", discriminatorType = DiscriminatorType.STRING)
@Getter
@Setter
@Table(name = "users")

abstract public class User {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name="user_id", unique = true, nullable = false)
    Long user_id;

    @Column(columnDefinition = "VARCHAR(50)", name = "first_name")
    String firstName;

    @Column(columnDefinition = "VARCHAR(50)", name = "last_name")
    String lastName;
    @JsonIgnore
    @Column(columnDefinition = "VARCHAR(100)", name = "username")
    String username;
    @JsonIgnore
    @Column(columnDefinition = "VARCHAR(255)", name = "password")
    String password;
    @Column(columnDefinition = "VARCHAR(255)", name = "email")
    String mailAddress;
    @JsonIgnore
    @Column(columnDefinition = "VARCHAR(9)", name = "phone_number")
    String phoneNumber;
    @JsonIgnore
    @Column(columnDefinition = "VARCHAR(4)", name = "phone_code")
    String phoneCode;
    @JsonIgnore
    @Embedded
    @AttributeOverrides({
            @AttributeOverride(name = "street", column = @Column(name = "user_street")),
            @AttributeOverride(name = "houseNumber", column = @Column(name = "user_house_number")),
            @AttributeOverride(name = "city", column = @Column(name = "user_city")),
            @AttributeOverride(name = "postalCode", column = @Column(name = "user_postal_code"))
    })
    private Address address;

    @JsonIgnore
    @Embedded
    @AttributeOverrides({
            @AttributeOverride(name = "street", column = @Column(name = "billing_street")),
            @AttributeOverride(name = "houseNumber", column = @Column(name = "billing_house_number")),
            @AttributeOverride(name = "city", column = @Column(name = "billing_city")),
            @AttributeOverride(name = "postalCode", column = @Column(name = "billing_postal_code"))
    })
    private Address billingAddress;

    public abstract Collection<CustomGrantedAuthority> getAuthorities();
}
