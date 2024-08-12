package cz.cvut.fel.nss.sem.DTO;

import cz.cvut.fel.nss.sem.entities.Fields.Rating;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class RatingDTO {
    private Long userId;
    private Integer ratingValue;
    private String comment;

    public RatingDTO(Rating rating) {
        this.userId = rating.getUser().getUser_id(); // předpokládáme, že Rating má metodu getUser(), která vrací User
        this.ratingValue = rating.getRatingValue();
        this.comment = rating.getComment();
    }
}
