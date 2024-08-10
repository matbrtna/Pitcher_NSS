package cz.cvut.fel.nss.sem.filters;

import cz.cvut.fel.nss.sem.entities.reservation.Reservation;
import cz.cvut.fel.nss.sem.repository.FieldRepository;
import cz.cvut.fel.nss.sem.repository.PlayerRepository;
import cz.cvut.fel.nss.sem.repository.ReservationRepository;
import cz.cvut.fel.nss.sem.repository.UserRepository;
import org.slf4j.LoggerFactory;
import org.slf4j.Logger;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

@Component
public class AvailabilityFilter implements Filter<Reservation> {
    private static final Logger logger = LoggerFactory.getLogger(AvailabilityFilter.class);

    private final ReservationRepository reservationRepository;
    private final PlayerRepository playerRepository;
    private final FieldRepository fieldRepository;

    @Autowired
    public AvailabilityFilter(ReservationRepository reservationRepository, PlayerRepository playerRepository, FieldRepository fieldRepository) {
        this.reservationRepository = reservationRepository;
        this.playerRepository = playerRepository;
        this.fieldRepository = fieldRepository;

    }

    @Override
    public Reservation execute(Reservation input) {
        // Check if the reservation is available
        logger.info("je to v execute");
        boolean isAvailable = checkAvailability(input);
        if(playerRepository.findByPlayerId(input.getReservatingPlayer().getUser_id()) == null){ //todo predelat na neco spravnyho
            return null;
        }
        if(fieldRepository.findByFieldId(input.getReservatedField().getField_id()) == null){
            return null;
        }

        if (!isAvailable) {
            logger.info("neproslo");

            return null;
        }
        logger.info("proslo");

        return input;
    }

    private boolean checkAvailability(Reservation reservation) {
        logger.info("je to ve funkci check availibility");
        // Logic to check if the reservation can be made (e.g., if the date is available)
        // This is just a placeholder for actual logic
        return reservationRepository.findConflictingReservations(reservation.getReservation_id(),reservation.getStartDateHour()) == null;
    }
}
