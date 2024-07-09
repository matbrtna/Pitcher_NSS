package cz.cvut.fel.nss.sem.controller;

import cz.cvut.fel.nss.sem.entities.Fields.Field;
import cz.cvut.fel.nss.sem.repository.FieldRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/api")
public class FieldController {

    @Autowired
    private FieldRepository fieldRepository;

    @GetMapping("/fields")
    public List<Field> fetchFields(){
        return fieldRepository.findAll();
    }
}
