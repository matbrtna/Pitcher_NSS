package cz.cvut.fel.nss.sem.entities.Fields;
import cz.cvut.fel.nss.sem.entities.*;

import java.util.ArrayList;
import java.util.List;


public class SportCenter {
    List<Field> fields;
    Address address;

    public SportCenter(Address address) {
        this.fields = new ArrayList<>();
        this.address = address;
    }

    public void addField(Field field) {
        fields.add(field);
    }

    public void addFields(List<Field> fields) {
        this.fields.addAll(fields);
    }
}
