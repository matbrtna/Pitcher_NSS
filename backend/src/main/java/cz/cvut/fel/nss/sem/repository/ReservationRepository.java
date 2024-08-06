package cz.cvut.fel.nss.sem.repository;

import cz.cvut.fel.nss.sem.entities.Fields.Field;
import cz.cvut.fel.nss.sem.entities.reservation.Reservation;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.time.LocalDateTime;
import java.util.Collection;
import java.util.List;

public interface ReservationRepository extends JpaRepository<Reservation, Long> {
    @Query("SELECT r FROM Reservation r WHERE r.reservatedField.field_id=:reservation_field_id AND r.endDateHour=:reservation_start")//todo query @Brtnamat
    Reservation findConflictingReservations( @Param("reservation_field_id") Long reservation_field_id, @Param("reservation_start") LocalDateTime reservation_start);
}
