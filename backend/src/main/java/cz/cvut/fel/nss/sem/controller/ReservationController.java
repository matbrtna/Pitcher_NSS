package cz.cvut.fel.nss.sem.controller;

import cz.cvut.fel.nss.sem.DTO.ReservationDTO;
import cz.cvut.fel.nss.sem.entities.Fields.Field;
import cz.cvut.fel.nss.sem.entities.Fields.SportCenter;
import cz.cvut.fel.nss.sem.entities.payments.Payment;
import cz.cvut.fel.nss.sem.entities.reservation.Reservation;
import cz.cvut.fel.nss.sem.entities.users.Player;
import cz.cvut.fel.nss.sem.filters.*;
import cz.cvut.fel.nss.sem.pipes.Pipe;
import cz.cvut.fel.nss.sem.repository.FieldRepository;
import cz.cvut.fel.nss.sem.repository.PlayerRepository;
import cz.cvut.fel.nss.sem.repository.ReservationRepository;
import cz.cvut.fel.nss.sem.repository.UserRepository;
import org.apache.kafka.common.errors.ResourceNotFoundException;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.actuate.autoconfigure.observation.ObservationProperties;
import org.springframework.cache.annotation.Cacheable;
import org.springframework.cache.annotation.EnableCaching;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import javax.swing.*;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

//@CrossOrigin(allowCredentials = "true")
@EnableCaching
@RestController
@RequestMapping("api/reservations")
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

    @PreAuthorize("hasAuthority('ROLE_PLAYER') || hasAnyAuthority('ROLE_OWNER')" )
    @Cacheable(value = "reservation", key = "#reservation_id")
    @CrossOrigin
    @GetMapping("/{reservation_id}")
    public ResponseEntity<ReservationDTO.Detailed> getReservation(@PathVariable Long reservation_id) {
//        Reservation reservation=reservationRepository.findById(reservation_id).get();
// if
        return ResponseEntity.ok(
                new ReservationDTO.Detailed(
                        reservationRepository.findById(reservation_id)
                                .orElseThrow(() -> new ResourceNotFoundException("Reservation not found"))
                ));
    }

    @Cacheable("Reservations")
    @CrossOrigin
    @GetMapping
    public ResponseEntity<List<ReservationDTO.Basic>> fetchReservations() {
        // Získání seznamu rezervací z repository
        List<Reservation> reservations = reservationRepository.findAll();

        // Převedení seznamu rezervací na seznam DTO
        List<ReservationDTO.Basic> ret = reservations.stream()
                .map(ReservationDTO.Basic::new)
                .collect(Collectors.toList());

        return ResponseEntity.ok(ret);
    }


    private Reservation generateReservationFromInput(ReservationDTO.Creating input){
        return new Reservation(
                playerRepository.findByPlayerId(input.getPlayer_id()),
                fieldRepository.findByFieldId(input.getField_id()),
                new Payment(),
                input.getStartDateHour(),
                input.getEndDateHour()
        );

    }

    @PreAuthorize("hasAuthority('ROLE_PLAYER')")
    @CrossOrigin
    @PostMapping("/check-availability")
    public ResponseEntity<String> checkReservationAvailability(@RequestBody ReservationDTO.Creating input) throws Exception {

//        if(reservation.getPayment() != null){
//            throw new Exception("Payment cant be added when checking avaibility.");
//        }

        logger.info("Check availability runned");
        List<Filter<Reservation>> filters = Arrays.asList(
                new UserValidationFilter(playerRepository),
                new FieldValidationFilter(fieldRepository),
                new DateValidationFilter(),
                new AvailabilityFilter(reservationRepository)
        );

        Reservation reservation = generateReservationFromInput(input);

        Pipe<Reservation> pipe = new Pipe<>(filters, reservation);

        logger.info("Executing filters");
        if (pipe.fire()) {
            return ResponseEntity.ok("Reservation is available. Proceed to payment.");
        }
        return ResponseEntity.status(HttpStatus.BAD_REQUEST).body("Reservation is not available.");
    }

    @PreAuthorize("hasAuthority('ROLE_PLAYER')")
    @CrossOrigin
    @PostMapping("/confirm-reservation")
    public ResponseEntity<ReservationDTO.Basic> confirmReservation(@RequestBody ReservationDTO.Creating input) throws Exception {

        checkReservationAvailability(input);
        Reservation reservation = generateReservationFromInput(input);


        PaymentFilter paymentFilter = new PaymentFilter(playerRepository);
        paymentFilter.execute(reservation);

        Player player= reservation.getReservatingPlayer();
        player.addReservation(reservation);
        logger.info(player.toString());
        reservation.getReservatedField().addReservation(reservation);
        Reservation savedReservation = reservationRepository.save(reservation);
        Player savedPlayer= playerRepository.save(player);
        logger.info(savedPlayer.toString());

         // Uložení rezervace

        ReservationDTO.Basic ret = new ReservationDTO.Basic(savedReservation);
        return ResponseEntity.ok(ret);
    }
}
