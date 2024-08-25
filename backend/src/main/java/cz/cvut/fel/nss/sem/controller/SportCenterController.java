package cz.cvut.fel.nss.sem.controller;

import com.nimbusds.oauth2.sdk.Response;
import cz.cvut.fel.nss.sem.DTO.ReservationDTO;
import cz.cvut.fel.nss.sem.DTO.SportCenterDTO;
import cz.cvut.fel.nss.sem.entities.Fields.Field;
import cz.cvut.fel.nss.sem.entities.Fields.SportCenter;
import cz.cvut.fel.nss.sem.repository.FieldRepository;
import cz.cvut.fel.nss.sem.repository.SportCenterRepository;
import org.apache.kafka.common.errors.ResourceNotFoundException;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.stream.Collectors;

@RestController
@RequestMapping("/api/sport-centers")
public class SportCenterController {

    private final SportCenterRepository sportCenterRepository;
    private final FieldRepository fieldRepository;

    @Autowired
    public SportCenterController(SportCenterRepository sportCenterRepository, FieldRepository fieldRepository) {
        this.sportCenterRepository = sportCenterRepository;
        this.fieldRepository = fieldRepository;
    }

    @CrossOrigin
    @GetMapping
    public ResponseEntity<List<SportCenterDTO.Basic>> fetchAllSportCenters() {
        // Získání seznamu sportcenterů z repository
        List<SportCenter> sportCenters = sportCenterRepository.findAll();

        // Převedení seznamu sportcenterů na seznam DTO
        List<SportCenterDTO.Basic> ret = sportCenters.stream()
                .map(SportCenterDTO.Basic::new)
                .collect(Collectors.toList());

        return ResponseEntity.ok(ret);
    }



    @CrossOrigin
    @PostMapping()
    public SportCenter addNewSportCenter(@RequestBody SportCenter sportCenter){
        return sportCenterRepository.save(sportCenter);
    }

    @CrossOrigin
    @PostMapping("/{sport_center_id}/addField")
    public ResponseEntity<Field> addFieldToSportCenter(
            @PathVariable Long sport_center_id,
//            @RequestParam Long ownerId,
            @RequestParam Integer width,
            @RequestParam Integer length) {

        SportCenter sportCenter = sportCenterRepository.findById(sport_center_id)
                .orElseThrow(() -> new ResourceNotFoundException("SportCenter not found"));

//        if(!sportCenter.getOwner().getUser_id().equals(ownerId)){
//            return ResponseEntity.status(HttpStatus.UNAUTHORIZED).build();
//        }

        Field newField = Field.builder()
                .width(width)
                .length(length)
                .build();
        Field savedField = fieldRepository.save(newField);

        sportCenter.addField(savedField);
        sportCenterRepository.save(sportCenter);

        return ResponseEntity.ok(savedField);
    }

    @CrossOrigin
    @DeleteMapping("/{sport_center_id}/removeField/{field_id}")
    public ResponseEntity<Void> removeFieldFromSportCenter(
            @PathVariable Long sport_center_id,
            @PathVariable Long field_id
//            @RequestParam Long ownerId
           ) {

        SportCenter sportCenter = sportCenterRepository.findById(sport_center_id)
                .orElseThrow(() -> new ResourceNotFoundException("SportCenter not found"));

//        if(!sportCenter.getOwner().getUser_id().equals(ownerId)){
//            return ResponseEntity.status(HttpStatus.UNAUTHORIZED).build();
//        }

        boolean removed = sportCenter.getFields().removeIf(field -> field.getField_id().equals(field_id));

        if(!removed){
            return ResponseEntity.notFound().build();
        }

        sportCenterRepository.save(sportCenter);
        return ResponseEntity.noContent().build();
    }


    @CrossOrigin
    @GetMapping("/{sport_center_id}")
    public ResponseEntity<SportCenterDTO.Detailed> getSportCenter(@PathVariable Long sport_center_id) {
        return ResponseEntity.ok(
                new SportCenterDTO.Detailed(
                        sportCenterRepository.findBySportCenterId(sport_center_id)
                ));
    }
}
