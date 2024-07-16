package cz.cvut.fel.nss.sem.controller;

import cz.cvut.fel.nss.sem.entities.reservation.Reservation;
import cz.cvut.fel.nss.sem.repository.ReservationRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/reservations")
public class ReservationController {

    private final ReservationRepository reservationRepository;

    @Autowired
    public ReservationController(ReservationRepository ReservationRepository) {
        this.reservationRepository = ReservationRepository;
    }

    @CrossOrigin
    @GetMapping
    public List<Reservation> fetchReservations(){
        return reservationRepository.findAll();
    }

    @CrossOrigin
    @PostMapping()
    public Reservation addNewReservation(@RequestBody Reservation Reservation){
        //TODO overit ze uzivatel zaplatil
        return reservationRepository.save(Reservation);
    }
}
