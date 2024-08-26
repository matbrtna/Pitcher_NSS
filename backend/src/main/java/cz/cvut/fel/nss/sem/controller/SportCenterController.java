package cz.cvut.fel.nss.sem.controller;

import com.nimbusds.oauth2.sdk.Response;
import cz.cvut.fel.nss.sem.DTO.ReservationDTO;
import cz.cvut.fel.nss.sem.DTO.SportCenterDTO;
import cz.cvut.fel.nss.sem.entities.Address;
import cz.cvut.fel.nss.sem.entities.Fields.Field;
import cz.cvut.fel.nss.sem.entities.Fields.SportCenter;
import cz.cvut.fel.nss.sem.entities.users.Owner;
import cz.cvut.fel.nss.sem.repository.FieldRepository;
import cz.cvut.fel.nss.sem.repository.SportCenterRepository;
import cz.cvut.fel.nss.sem.repository.UserRepository;
import org.apache.kafka.common.errors.ResourceNotFoundException;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.cache.annotation.Cacheable;
import org.springframework.cache.annotation.EnableCaching;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

@RestController
@RequestMapping("/api/sport-centers")
@EnableCaching
public class SportCenterController {

    @Autowired
    UserRepository userRepository;

    @Autowired


    private final SportCenterRepository sportCenterRepository;
    private final FieldRepository fieldRepository;

    @Autowired
    public SportCenterController(SportCenterRepository sportCenterRepository, FieldRepository fieldRepository) {
        this.sportCenterRepository = sportCenterRepository;
        this.fieldRepository = fieldRepository;
    }

    @Cacheable("sportCenters")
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

    @Cacheable(value = "sportCenters", key = "#sport_center_id")
    @CrossOrigin
    @GetMapping("/{sport_center_id}")
    public ResponseEntity<SportCenterDTO.Detailed> getSportCenter(@PathVariable Long sport_center_id) {
        return ResponseEntity.ok(
                new SportCenterDTO.Detailed(
                        sportCenterRepository.findBySportCenterId(sport_center_id)
                ));
    }

    @CrossOrigin
    @PostMapping("/fill")
    public ResponseEntity<Boolean> fillField(){
        for (int i = 1; i < 40; i++) {
            Owner owner1 = Owner.builder()
                    .firstName("Jane")
                    .lastName("Smith")
                    .username("janesmith" + i)
                    .password("password456")
                    .mailAddress("jane.smith@example.com")
                    .phoneNumber("987654321")
                    .phoneCode("5678")
                    .address(Address.builder()
                            .street("Broadway")
                            .houseNumber("456")
                            .city("Los Angeles")
                            .postalCode("90001")
                            .build())
                    .build();
            userRepository.save(owner1);
            SportCenter sportCenter = SportCenter.builder()
                    .fields(new ArrayList<>())
                    .address(Address.builder()
                            .street("Main Street")
                            .houseNumber("123")
                            .city("New York")
                            .postalCode("10001")
                            .build())
                    .owner(owner1).build();

            sportCenterRepository.save(sportCenter);
            owner1.addSportCenter(sportCenter);
            userRepository.save(owner1);

            Field field1 = Field.builder().width(250).length(250).sportCenter(sportCenter).build();
            Field field2 = Field.builder().width(200).length(220).sportCenter(sportCenter).build();
            Field field3 = Field.builder().width(150).length(200).sportCenter(sportCenter).build();

            fieldRepository.save(field1);
            fieldRepository.save(field2);
            fieldRepository.save(field3);
        }
                return ResponseEntity.ok(true);

    }
}
