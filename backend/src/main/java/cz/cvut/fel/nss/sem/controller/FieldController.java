package cz.cvut.fel.nss.sem.controller;

import com.nimbusds.oauth2.sdk.Response;
import cz.cvut.fel.nss.sem.entities.Fields.Field;
import cz.cvut.fel.nss.sem.repository.FieldRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/fields")
public class FieldController {

    private final FieldRepository fieldRepository;

    @Autowired
    public FieldController(FieldRepository fieldRepository) {
        this.fieldRepository = fieldRepository;
    }

    @CrossOrigin
    @GetMapping
    public List<Field> fetchFields(){
        return fieldRepository.findAll();
    }

    @CrossOrigin
    @GetMapping("/getByDimensions")
    public List<Field> getFieldsByDimensions(@RequestParam Integer length, @RequestParam Integer width){
        return fieldRepository.findByWidthAndLength(length, width);
    }

    @CrossOrigin
    @PostMapping()
    public Field addNewField(@RequestBody Field field){
        //TODO: Ověření že uživatel je Owner
        return fieldRepository.save(field);
    }
}
