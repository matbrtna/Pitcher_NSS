package cz.cvut.fel.nss.sem.DTO;
import cz.cvut.fel.nss.sem.entities.Address;
import cz.cvut.fel.nss.sem.entities.payments.Payment;
import cz.cvut.fel.nss.sem.entities.payments.PaymentType;
import cz.cvut.fel.nss.sem.entities.reservation.Reservation;
import cz.cvut.fel.nss.sem.repository.FieldRepository;
import cz.cvut.fel.nss.sem.repository.PlayerRepository;
import cz.cvut.fel.nss.sem.repository.UserRepository;
import lombok.*;
import org.springframework.beans.factory.annotation.Autowired;

import java.time.LocalDateTime;

@Data
public class ReservationDTO {

    @Data
    public static final class Basic {
        private Long reservationId;
        private Long playerId;
        private Long fieldId;
        private Address address;
        private LocalDateTime startDateHour;
        private LocalDateTime endDateHour;

        PlayerRepository playerRepository;
        FieldRepository fieldRepository;

        public Basic(Reservation reservation){
            reservationId = reservation.getReservation_id();
            playerId = reservation.getReservatingPlayer().getUser_id();
            fieldId = reservation.getReservatedField().getField_id();
            address = reservation.getReservatedField().getSportCenter().getAddress();
            startDateHour = reservation.getStartDateHour();
            endDateHour = reservation.getEndDateHour();
        }

    }

    @Data
    public static final class Detailed {
        private Long reservationId;
        private PlayerDTO.Basic reservatingPlayer;
        private FieldDTO.Basic reservatedField;
        private Address address;
        private PaymentType paymentType;
        private LocalDateTime startDateHour;
        private LocalDateTime endDateHour;
        private Payment payment;
        PlayerRepository playerRepository;
        FieldRepository fieldRepository;

        public Detailed(Reservation reservation){
            reservationId = reservation.getReservation_id();
            address = reservation.getReservatedField().getSportCenter().getAddress();
            reservatingPlayer = new PlayerDTO.Basic(reservation.getReservatingPlayer());
            reservatedField = new FieldDTO.Basic(reservation.getReservatedField());
            paymentType = reservation.getPayment().getPaymentType();
            payment = reservation.getPayment();
            startDateHour = reservation.getStartDateHour();
            endDateHour = reservation.getEndDateHour();
        }
    }

    @Data
    public static final class Creating {
        private Long player_id;
        private Long field_id;
        private LocalDateTime startDateHour;
        private LocalDateTime endDateHour;

        public Creating(Long player_id, Long field_id,LocalDateTime startDateHour, LocalDateTime endDateHour){
            this.player_id = player_id;
            this.field_id = field_id;
            this.startDateHour = startDateHour;
            this.endDateHour = endDateHour;
        }
    }

}