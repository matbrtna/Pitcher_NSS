package cz.cvut.fel.nss.sem.entities.Fields;

import nss.entities.users.User;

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
