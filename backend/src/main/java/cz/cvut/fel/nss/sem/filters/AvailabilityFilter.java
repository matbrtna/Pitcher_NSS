package cz.cvut.fel.nss.sem.filters;

import cz.cvut.fel.nss.sem.entities.reservation.Reservation;
import cz.cvut.fel.nss.sem.repository.ReservationRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

@Component
public class AvailabilityFilter implements Filter<Reservation> {

    private final ReservationRepository reservationRepository;

    @Autowired
    public AvailabilityFilter(ReservationRepository reservationRepository) {
        this.reservationRepository = reservationRepository;
    }

    @Override
    public Reservation execute(Reservation input) {
        // Check if the reservation is available
        boolean isAvailable = checkAvailability(input);
        if (!isAvailable) {
            return null;
        }
        return input;
    }

    private boolean checkAvailability(Reservation reservation) {
        // Logic to check if the reservation can be made (e.g., if the date is available)
        // This is just a placeholder for actual logic
        return reservationRepository.findConflictingReservations(reservation.getReservation_id(),reservation.getStartDateHour()) == null;
    }
}
