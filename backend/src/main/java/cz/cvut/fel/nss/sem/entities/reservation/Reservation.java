package cz.cvut.fel.nss.sem.entities.reservation;

import cz.cvut.fel.nss.sem.entities.users.*;
import cz.cvut.fel.nss.sem.entities.payments.*;
import cz.cvut.fel.nss.sem.entities.Fields.*;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.Setter;

import java.time.LocalDateTime;

@Entity
@AllArgsConstructor
@Builder
@Getter
@Setter
public class Reservation {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    Long reservation_id;

    @ManyToOne
    @JoinColumn(name = "user_id")
    Player reservatingPlayer;

    @ManyToOne
    @JoinColumn(name = "field_id")
    Field reservatedField;

    @Embedded
    Payment payment;

    LocalDateTime startDateHour;

    LocalDateTime endDateHour;

    public Reservation(Player player, Field reservatedField, Payment payment, LocalDateTime startDateHour, LocalDateTime endDateHour) {
        this.reservatingPlayer = player;
        this.reservatedField = reservatedField;
        this.payment = payment;
        this.startDateHour = startDateHour;
        this.endDateHour = endDateHour;
    }

    public Reservation() {

    }


}
