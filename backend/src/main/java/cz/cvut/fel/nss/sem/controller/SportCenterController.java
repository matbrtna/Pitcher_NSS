package cz.cvut.fel.nss.sem.controller;

import cz.cvut.fel.nss.sem.DTO.SportCenterDTO;
import cz.cvut.fel.nss.sem.entities.Fields.Field;
import cz.cvut.fel.nss.sem.entities.Fields.SportCenter;
import cz.cvut.fel.nss.sem.services.SportCenterService;
import org.apache.kafka.common.errors.ResourceNotFoundException;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.cache.annotation.EnableCaching;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/sport-centers")
@EnableCaching
public class SportCenterController {

    private final SportCenterService sportCenterService;

    @Autowired
    public SportCenterController(SportCenterService sportCenterService) {
        this.sportCenterService = sportCenterService;
    }

    @CrossOrigin
    @GetMapping
    public ResponseEntity<List<SportCenterDTO.Basic>> fetchAllSportCenters() {
        List<SportCenterDTO.Basic> sportCenters = sportCenterService.getAllSportCenters();
        return ResponseEntity.ok(sportCenters);
    }

    @PreAuthorize("hasAuthority('ROLE_OWNER') || hasAuthority('ROLE_ADMIN')")
    @CrossOrigin
    @PostMapping("/{sport_center_id}/addField")
    public ResponseEntity<Field> addFieldToSportCenter(
            @PathVariable Long sport_center_id,
            @RequestParam Integer width,
            @RequestParam Integer length) {
        Field field = sportCenterService.addFieldToSportCenter(sport_center_id, width, length);
        return ResponseEntity.ok(field);
    }

    @PreAuthorize("hasAuthority('ROLE_OWNER') || hasAuthority('ROLE_ADMIN')")
    @CrossOrigin
    @PostMapping("/addSportCenter")
    public ResponseEntity<Boolean> addSportCenter(@RequestBody SportCenter sportCenter) {
        boolean result = sportCenterService.addSportCenter(sportCenter);
        return ResponseEntity.ok(result);
    }

    @PreAuthorize("hasAuthority('ROLE_OWNER') || hasAuthority('ROLE_ADMIN')")
    @CrossOrigin
    @DeleteMapping("/removeSportCenter")
    public ResponseEntity<Boolean> removeSportCenter(@RequestParam Long sport_center_id) throws ResourceNotFoundException {
        boolean result = sportCenterService.removeSportCenter(sport_center_id);
        return ResponseEntity.ok(result);
    }

    @PreAuthorize("hasAuthority('ROLE_OWNER') || hasAuthority('ROLE_ADMIN')")
    @CrossOrigin
    @DeleteMapping("/{sport_center_id}/removeField/{field_id}")
    public ResponseEntity<Void> removeFieldFromSportCenter(
            @PathVariable Long sport_center_id,
            @PathVariable Long field_id) {
        sportCenterService.removeFieldFromSportCenter(sport_center_id, field_id);
        return ResponseEntity.ok().build();
    }

    @CrossOrigin
    @GetMapping("/{sport_center_id}")
    public ResponseEntity<SportCenterDTO.Basic> getSportCenter(@PathVariable Long sport_center_id) {
        SportCenterDTO.Basic sportCenter = sportCenterService.getSportCenter(sport_center_id);
        return ResponseEntity.ok(sportCenter);
    }

    @CrossOrigin
    @PostMapping("/fill")
    public ResponseEntity<Boolean> fillField() {
        boolean result = sportCenterService.fillField();
        return ResponseEntity.ok(result);
    }
}
