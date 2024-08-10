package cz.cvut.fel.nss.sem.filters;
import cz.cvut.fel.nss.sem.entities.reservation.Reservation;

import cz.cvut.fel.nss.sem.repository.FieldRepository;
import cz.cvut.fel.nss.sem.repository.PlayerRepository;
import cz.cvut.fel.nss.sem.repository.ReservationRepository;
import cz.cvut.fel.nss.sem.repository.UserRepository;
import lombok.NoArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

@Component
public class PaymentFilter implements Filter<Reservation>{

    private final ReservationRepository reservationRepository;
    private final PlayerRepository playerRepository;
    private final FieldRepository fieldRepository;

    @Autowired
    public PaymentFilter(ReservationRepository reservationRepository, PlayerRepository playerRepository, FieldRepository fieldRepository) {
        this.reservationRepository = reservationRepository;
        this.playerRepository  = playerRepository;
        this.fieldRepository = fieldRepository;
    }

    @Override
    public Reservation execute(Reservation reservation) {
        return reservation;
    }
}

