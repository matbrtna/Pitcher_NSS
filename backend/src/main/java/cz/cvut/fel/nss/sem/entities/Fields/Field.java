package cz.cvut.fel.nss.sem.entities.Fields;

import cz.cvut.fel.nss.sem.entities.reservation.ReservationCalendar;
import jakarta.persistence.*;
import lombok.*;

import java.io.Serializable;
import java.util.*;

@Entity
@AllArgsConstructor
@Builder
@Getter
@Setter
@Table(name = "fields")
public class Field implements Serializable {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long field_id;

    @Column(name = "width")
    private Integer width;

    @Column(name = "length")
    private Integer length;

    @ElementCollection
    @CollectionTable(name = "field_ratings", joinColumns = @JoinColumn(name = "id"))
    @Column(name = "rating_value")
    private List<Integer> ratings = new ArrayList<>();

    @Embedded
    private ReservationCalendar reservationCalendar;

    @ManyToOne
    @JoinColumn(name = "sport_center_id", nullable = false)
    private SportCenter sportCenter;

    public Field() {
        this.reservationCalendar = new ReservationCalendar();
    }

    public Field(SportCenter sportCenter) {
        this.sportCenter = sportCenter;
        sportCenter.addField(this);
    }

    public Field(Integer width, Integer length) {
        this.width = width;
        this.length = length;
        this.reservationCalendar = new ReservationCalendar();
    }

    public Field(Integer width, Integer length, List<Integer> ratings, SportCenter sportCenter) {
        this.width = width;
        this.length = length;
        this.ratings = ratings;
        this.sportCenter = sportCenter;
        this.reservationCalendar = new ReservationCalendar();
    }

    public void addRating(int ratingValue) {
        ratings.add(ratingValue);
    }
}
