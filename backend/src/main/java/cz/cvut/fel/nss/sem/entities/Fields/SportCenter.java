package cz.cvut.fel.nss.sem.entities.Fields;
import cz.cvut.fel.nss.sem.entities.*;
import cz.cvut.fel.nss.sem.entities.users.Owner;
import jakarta.persistence.Embeddable;
import jakarta.persistence.Entity;

import java.util.ArrayList;
import java.util.List;
import java.util.UUID;


//@Entity
@Embeddable
public class SportCenter {
    List<Field> fields;
    Address address;
    Long id;
    //todo vazba one to many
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
