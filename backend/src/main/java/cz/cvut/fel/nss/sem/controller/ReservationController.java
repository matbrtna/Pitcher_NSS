package cz.cvut.fel.nss.sem.controller;

import cz.cvut.fel.nss.sem.entities.reservation.Reservation;
import cz.cvut.fel.nss.sem.filters.*;
import cz.cvut.fel.nss.sem.pipes.Pipe;
import cz.cvut.fel.nss.sem.repository.FieldRepository;
import cz.cvut.fel.nss.sem.repository.PlayerRepository;
import cz.cvut.fel.nss.sem.repository.ReservationRepository;
import cz.cvut.fel.nss.sem.repository.UserRepository;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import javax.swing.*;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

//@CrossOrigin(allowCredentials = "true")
@RestController
@RequestMapping("/api/reservations")
public class ReservationController {
    private static final Logger logger = LoggerFactory.getLogger(ReservationController.class);

    private final ReservationRepository reservationRepository;
    private final PlayerRepository playerRepository;
    private final FieldRepository fieldRepository;

    @Autowired
    public ReservationController(ReservationRepository reservationRepository, PlayerRepository playerRepository, FieldRepository fieldRepository) {
        this.reservationRepository = reservationRepository;
        this.playerRepository = playerRepository;
        this.fieldRepository = fieldRepository;
    }


    @CrossOrigin
    @GetMapping
    public List<Reservation> fetchReservations(){
        return reservationRepository.findAll();
    }

    @CrossOrigin
    @PostMapping("/check-availability")
    public ResponseEntity<String> checkReservationAvailability(@RequestBody Reservation reservation) {
        logger.info("Check availability runned");
        List<Filter<Reservation>> filters = Arrays.asList(
            new UserValidationFilter(playerRepository),
            new FieldValidationFilter(fieldRepository),
            new AvailabilityFilter(reservationRepository),
                new DateValidationFilter()
        );

        Pipe<Reservation> pipe = new Pipe<>(filters, reservation);

        logger.info("jde se na execute");
        if(pipe.fire()){
            return ResponseEntity.ok("Reservation is available. Proceed to payment.");
        }
        return ResponseEntity.status(HttpStatus.BAD_REQUEST).body("Reservation is not available.");
    }


    @CrossOrigin
    @PostMapping("/confirm-reservation")
    public ResponseEntity<Reservation> confirmReservation(@RequestBody Reservation reservation) {

        try{
            checkReservationAvailability(reservation);
        }
        catch(IllegalArgumentException e){
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(null); // Platba neproběhla
        }

        // Zde se již neověřuje dostupnost, ta byla ověřena dříve
        PaymentFilter paymentFilter = new PaymentFilter(playerRepository);
        try {
            try {
                paymentFilter.execute(reservation); // Ověření platby
            } catch (Exception e) {
                throw new RuntimeException(e);
            }
            Reservation savedReservation = reservationRepository.save(reservation); // Uložení rezervace
            return ResponseEntity.ok(savedReservation);
        } catch (IllegalArgumentException e) {
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(null); // Platba neproběhla
        }
    }



//    @CrossOrigin
//    @PostMapping()
//    public Reservation addNewReservation(@RequestBody Reservation reservation){
//        //TODO overit ze uzivatel zaplatil
//        List<Filter<Reservation>> filters = new ArrayList<>();
//        filters.add(new AvailabilityFilter(reservationRepository)); // Add filters here
//        filters.add(new PaymentFilter(reservationRepository)); // Add more filters as needed
//
//        Pipe<Reservation> pipe = new Pipe<>(filters, reservation);
//        if(!pipe.fire()){
//            return null;
//        }
//        return reservationRepository.save(reservation);
//    }
}
