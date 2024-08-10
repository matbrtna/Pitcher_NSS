package cz.cvut.fel.nss.sem.entities.Fields;

import cz.cvut.fel.nss.sem.entities.users.User;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Embeddable
@NoArgsConstructor
@AllArgsConstructor
@Getter
@Setter
public class Rating {

    @ManyToOne(fetch = FetchType.LAZY) // nebo FetchType.EAGER podle potřeby
    @JoinColumn(name = "user_id") // sloupec v tabulce field_ratings
    private User user;
    

    @Column(name = "rating_value")
    private Integer ratingValue;

    @Column(name = "comment")
    private String comment;
}
