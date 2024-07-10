package cz.cvut.fel.nss.sem;

import cz.cvut.fel.nss.sem.entities.Fields.Field;
import cz.cvut.fel.nss.sem.repository.FieldRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

import static java.lang.System.Logger.Level.DEBUG;

@SpringBootApplication
public class SemApplication implements CommandLineRunner {

    public static void main(String[] args) {
        SpringApplication.run(SemApplication.class, args);
    }

    @Autowired
    private FieldRepository fieldRepository;

    @Override
    public void run (String[] args) throws Exception{
//        Field field1 = Field.builder().width(250).length(250).build();
//        Field field2 = Field.builder().width(200).length(220).build();
//        Field field3 = Field.builder().width(150).length(200).build();
//        fieldRepository.save(field1);
//        fieldRepository.save(field2);
//        fieldRepository.save(field3);
    }

}
