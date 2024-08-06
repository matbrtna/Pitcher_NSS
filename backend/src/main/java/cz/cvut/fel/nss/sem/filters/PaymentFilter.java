package cz.cvut.fel.nss.sem.filters;
import cz.cvut.fel.nss.sem.entities.reservation.Reservation;

import cz.cvut.fel.nss.sem.repository.ReservationRepository;
import lombok.NoArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

@Component
public class PaymentFilter implements Filter<Reservation>{

    private final ReservationRepository reservationRepository;

    @Autowired
    public PaymentFilter(ReservationRepository reservationRepository) {
        this.reservationRepository = reservationRepository;
    }

    @Override
    public Reservation execute(Reservation reservation) {
        return null;
    }
}

