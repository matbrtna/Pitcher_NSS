package cz.cvut.fel.nss.sem.repository;

import cz.cvut.fel.nss.sem.entities.Fields.SportCenter;
import cz.cvut.fel.nss.sem.entities.reservation.Reservation;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.time.LocalDateTime;
import java.util.List;

public interface ReservationRepository extends JpaRepository<Reservation, Long> {
    @Query("SELECT r FROM Reservation r WHERE r.reservatedField.field_id=:reservation_field_id AND r.startDateHour=:reservation_start")
    List<Reservation> findConflictingReservations(@Param("reservation_field_id") Long reservation_field_id, @Param("reservation_start") LocalDateTime reservation_start);


    @Query("SELECT r FROM Reservation r WHERE r.reservatedField.field_id = :reservation_field_id " +
           "AND (r.startDateHour < :reservation_end AND (r.endDateHour > :reservation_start OR r.endDateHour = :reservation_end)) ")
    List<Reservation> findConflictingReservations(@Param("reservation_field_id") Long reservation_field_id,
                                                  @Param("reservation_start") LocalDateTime reservation_start,
                                                  @Param("reservation_end") LocalDateTime reservation_end);

    @Query("SELECT r FROM Reservation r WHERE r.reservation_id= :reservation_id")
    Reservation findByReservationId(@Param("reservation_id") Long reservation_id);
}

