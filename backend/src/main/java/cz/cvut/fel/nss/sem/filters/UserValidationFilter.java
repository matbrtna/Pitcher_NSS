package cz.cvut.fel.nss.sem.filters;

import cz.cvut.fel.nss.sem.entities.reservation.Reservation;
import cz.cvut.fel.nss.sem.entities.users.Player;
import cz.cvut.fel.nss.sem.entities.reservation.*;
import cz.cvut.fel.nss.sem.entities.users.User;
import cz.cvut.fel.nss.sem.repository.PlayerRepository;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.http.HttpEntity;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;

public class UserValidationFilter implements Filter<Reservation> {
        private final PlayerRepository playerRepository;
    private static final Logger logger = LoggerFactory.getLogger(UserValidationFilter.class);

    public UserValidationFilter(PlayerRepository playerRepository) {
        this.playerRepository = playerRepository;
    }


    @Override
    public Reservation execute(Reservation input) throws Exception {
        Player player = playerRepository.findByPlayerId(input.getReservatingPlayer().getUser_id());
        if (player == null) {
            logger.warn("Player with ID {} not found", input.getReservatingPlayer().getUser_id());
            throw new Exception("Player with ID " + input.getReservatingPlayer().getUser_id() + " not found");
        }
        return input;
    }
}
