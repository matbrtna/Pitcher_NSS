package cz.cvut.fel.nss.sem.DTO;

import cz.cvut.fel.nss.sem.entities.reservation.ReservationCalendar;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;
import java.util.stream.Collectors;

@Data
public class ReservationCalendarDTO {
    private List<ReservationDTO.Basic> reservations;

    public ReservationCalendarDTO(ReservationCalendar calendar) {
        this.reservations = calendar.getReservations().stream()
                .map(ReservationDTO.Basic::new)
                .collect(Collectors.toList());
    }
}
