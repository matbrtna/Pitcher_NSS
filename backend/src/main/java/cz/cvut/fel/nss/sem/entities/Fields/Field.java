package cz.cvut.fel.nss.sem.entities.Fields;

import cz.cvut.fel.nss.sem.entities.reservation.ReservationCalendar;
import jakarta.persistence.*;
import lombok.*;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;

@Entity
@AllArgsConstructor
@Builder
@Getter
@Setter
@Table(name = "fields")
public class Field {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long field_id;

    @Column(name = "width")
    private Integer width;

    @Column(name = "length")
    private Integer length;

    @ElementCollection
    @CollectionTable(name = "field_ratings", joinColumns = @JoinColumn(name = "field_id"))
    @Column(name = "rating_value")
    private List<Rating> ratings = new ArrayList<>();

    @Embedded
    private ReservationCalendar reservationCalendar;

    public Field() {
        this.reservationCalendar = new ReservationCalendar();
    }

    public Field(Integer width, Integer length) {
        this.width = width;
        this.length = length;
        this.reservationCalendar = new ReservationCalendar();
    }

    public Field(Integer width, Integer length, List<Rating> ratings) {
        this.width = width;
        this.length = length;
        this.ratings = ratings;
        this.reservationCalendar = new ReservationCalendar();
    }

    public void addRating(Rating ratingValue) {
        ratings.add(ratingValue);
    }
}
