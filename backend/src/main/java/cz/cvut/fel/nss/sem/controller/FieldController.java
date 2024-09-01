package cz.cvut.fel.nss.sem.controller;

import com.nimbusds.oauth2.sdk.Response;
import cz.cvut.fel.nss.sem.DTO.ReservationCalendarDTO;
import cz.cvut.fel.nss.sem.entities.Fields.Field;
import cz.cvut.fel.nss.sem.entities.Fields.SportCenter;
import cz.cvut.fel.nss.sem.entities.reservation.Reservation;
import cz.cvut.fel.nss.sem.entities.reservation.ReservationCalendar;
import cz.cvut.fel.nss.sem.repository.FieldRepository;
import cz.cvut.fel.nss.sem.repository.SportCenterRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/fields")
public class FieldController {

    private final FieldRepository fieldRepository;
    private final SportCenterRepository sportCenterRepository;

    @Autowired
    public FieldController(FieldRepository fieldRepository, SportCenterRepository sportCenterRepository) {
        this.fieldRepository = fieldRepository;
        this.sportCenterRepository = sportCenterRepository;
    }

    @GetMapping(path = "getReservations/{field_id}")
    public ResponseEntity<ReservationCalendarDTO> getField(@PathVariable Long field_id) {
        ReservationCalendar resCal = fieldRepository.findByFieldId(field_id).getReservationCalendar();
        return ResponseEntity.ok(new ReservationCalendarDTO(resCal));
    }

}
