package cz.cvut.fel.nss.sem.entities.Fields;

import cz.cvut.fel.nss.sem.entities.users.*;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;

import java.util.UUID;


@Entity
public class Rating {
    User user;
    Integer rating;
    String comment;

    public Rating(User user, Integer rating, String comment) {
        this.user = user;
        this.rating = rating;
        this.comment = comment;
    }
}
