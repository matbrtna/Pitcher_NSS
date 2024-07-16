package cz.cvut.fel.nss.sem.controller;

import com.nimbusds.oauth2.sdk.Response;
import cz.cvut.fel.nss.sem.entities.Fields.Field;
import cz.cvut.fel.nss.sem.entities.Fields.SportCenter;
import cz.cvut.fel.nss.sem.repository.FieldRepository;
import cz.cvut.fel.nss.sem.repository.SportCenterRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/sportcenters")
public class SportCenterController {

    private final SportCenterRepository sportCenterRepository;

    @Autowired
    public SportCenterController(SportCenterRepository sportCenterRepository) {
        this.sportCenterRepository = sportCenterRepository;
    }

    @CrossOrigin
    @GetMapping
    public List<SportCenter> fetchFields(){
        return sportCenterRepository.findAll();
    }


    @CrossOrigin
    @PostMapping()
    public SportCenter addNewSportCenter(@RequestBody SportCenter sportCenter){
        return sportCenterRepository.save(sportCenter);
    }
}
