//package cz.cvut.fel.nss.sem.controller;
//
//import cz.cvut.fel.nss.sem.DTO.ReservationCalendarDTO;
//import cz.cvut.fel.nss.sem.DTO.ReservationDTO;
//import cz.cvut.fel.nss.sem.entities.reservation.Reservation;
//import cz.cvut.fel.nss.sem.entities.reservation.ReservationCalendar;
//import cz.cvut.fel.nss.sem.repository.FieldRepository;
//import cz.cvut.fel.nss.sem.repository.ReservationCalendarRepository;
//import org.apache.kafka.common.errors.ResourceNotFoundException;
//import org.springframework.http.ResponseEntity;
//import org.springframework.web.bind.annotation.*;
//
//import java.util.List;
//import java.util.stream.Collectors;
//
//@RestController
//@RequestMapping("/api/reservationsCalendar")
//public class ReservationCalendarController {
//
//    FieldRepository fieldRepository;
//    ReservationCalendarRepository reservationCalendarRepository;
//    @CrossOrigin
//    @GetMapping("/{field_id}/{reservation_id}")
//    public ResponseEntity<ReservationCalendarDTO> getReservation(@PathVariable Long field_id, @PathVariable Long reservation_id) {
//        fieldRepository.getCallendar()
//
//        return ResponseEntity.ok(
//                new ReservationDTO.Detailed(
//                        reservationCalendarRepository.findById(reservation_id)
//                                .orElseThrow(() -> new ResourceNotFoundException("Reservation not found"))
//                ));
//    }
//
//    @CrossOrigin
//    @GetMapping
//    public ResponseEntity<List<ReservationDTO.Basic>> fetchReservations() {
//        // Získání seznamu rezervací z repository
//        List<Reservation> reservations = reservationRepository.findAll();
//
//        // Převedení seznamu rezervací na seznam DTO
//        List<ReservationDTO.Basic> ret = reservations.stream()
//                .map(ReservationDTO.Basic::new)
//                .collect(Collectors.toList());
//
//        return ResponseEntity.ok(ret);
//    }
//
//}
