package cz.cvut.fel.nss.sem.controller;

import com.nimbusds.oauth2.sdk.Response;
import cz.cvut.fel.nss.sem.entities.Fields.Field;
import cz.cvut.fel.nss.sem.entities.Fields.SportCenter;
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

    @CrossOrigin
    @GetMapping("/getByDimensions")
    public List<Field> getFieldsByDimensions(@RequestParam Integer length, @RequestParam Integer width){
        return fieldRepository.findByWidthAndLength(length, width);
    }




}
