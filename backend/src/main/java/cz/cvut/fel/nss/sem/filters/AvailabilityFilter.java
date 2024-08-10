package cz.cvut.fel.nss.sem.filters;

import cz.cvut.fel.nss.sem.entities.Fields.Field;
import cz.cvut.fel.nss.sem.entities.reservation.Reservation;
import cz.cvut.fel.nss.sem.entities.users.Player;
import cz.cvut.fel.nss.sem.repository.FieldRepository;
import cz.cvut.fel.nss.sem.repository.PlayerRepository;
import cz.cvut.fel.nss.sem.repository.ReservationRepository;
import cz.cvut.fel.nss.sem.repository.UserRepository;
import org.slf4j.LoggerFactory;
import org.slf4j.Logger;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Component;

@Component
public class AvailabilityFilter implements Filter<Reservation> {
    private static final Logger logger = LoggerFactory.getLogger(AvailabilityFilter.class);

    private final ReservationRepository reservationRepository;

    @Autowired
    public AvailabilityFilter(ReservationRepository reservationRepository) {
        this.reservationRepository = reservationRepository;

    }

    @Override
    public Reservation execute(Reservation input) throws Exception{
        logger.info("Entering execute method availability");

        // Check availability
        boolean isAvailable = checkAvailability(input);
        if (!isAvailable) {
            logger.info("Reservation is not available");
            throw new Exception("Reservation is not available");
        }

        logger.info("Reservation is available and is being processed");
        return input; // 200 OK
    }



    private boolean checkAvailability(Reservation reservation) {
        logger.info("je to ve funkci check availibility");
        // Logic to check if the reservation can be made (e.g., if the date is available)
        // This is just a placeholder for actual logic
        return reservationRepository.findConflictingReservations(reservation.getReservation_id(),reservation.getStartDateHour()) == null;
    }
}
