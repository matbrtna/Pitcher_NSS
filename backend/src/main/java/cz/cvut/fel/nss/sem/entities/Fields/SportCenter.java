package cz.cvut.fel.nss.sem.entities.Fields;
import cz.cvut.fel.nss.sem.entities.*;
import cz.cvut.fel.nss.sem.entities.users.Owner;
import jakarta.persistence.*;

import java.util.ArrayList;
import java.util.List;
import java.util.UUID;


@Entity
public class SportCenter {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    Long sport_center_id;

    @OneToMany(cascade = CascadeType.ALL)
    List<Field> fields;

    @Embedded
    @AttributeOverrides({
            @AttributeOverride(name = "street", column = @Column(name = "sports_center_street")),
            @AttributeOverride(name = "houseNumber", column = @Column(name = "sports_center_house_number")),
            @AttributeOverride(name = "city", column = @Column(name = "sports_center_city")),
            @AttributeOverride(name = "postalCode", column = @Column(name = "sports_center_postal_code"))
    })
    Address address;

    @ManyToOne
    @JoinColumn(name="user_id")
    Owner owner;

    public SportCenter(Address address) {
        this.fields = new ArrayList<>();
        this.address = address;
    }

    public SportCenter() {

    }

    public void addField(Field field) {
        fields.add(field);
    }

    public void addFields(List<Field> fields) {
        this.fields.addAll(fields);
    }
}
