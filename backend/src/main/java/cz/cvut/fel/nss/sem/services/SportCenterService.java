package cz.cvut.fel.nss.sem.services;

import cz.cvut.fel.nss.sem.DTO.SportCenterDTO;
import cz.cvut.fel.nss.sem.entities.Address;
import cz.cvut.fel.nss.sem.entities.Fields.Field;
import cz.cvut.fel.nss.sem.entities.Fields.SportCenter;
import cz.cvut.fel.nss.sem.entities.users.Admin;
import cz.cvut.fel.nss.sem.entities.users.Owner;
import cz.cvut.fel.nss.sem.entities.users.User;
import cz.cvut.fel.nss.sem.repository.FieldRepository;
import cz.cvut.fel.nss.sem.repository.SportCenterRepository;
import cz.cvut.fel.nss.sem.repository.UserRepository;
import org.apache.kafka.common.errors.ResourceNotFoundException;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.cache.annotation.Cacheable;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

@Service
public class SportCenterService {

    private final SportCenterRepository sportCenterRepository;
    private final FieldRepository fieldRepository;
    private final UserRepository userRepository;

    @Autowired
    public SportCenterService(SportCenterRepository sportCenterRepository, FieldRepository fieldRepository, UserRepository userRepository) {
        this.sportCenterRepository = sportCenterRepository;
        this.fieldRepository = fieldRepository;
        this.userRepository = userRepository;
    }

    @Cacheable("sportCenters")
    public List<SportCenterDTO.Basic> getAllSportCenters() {
        List<SportCenter> sportCenters = sportCenterRepository.findAll();
        return sportCenters.stream()
                .map(SportCenterDTO.Basic::new)
                .collect(Collectors.toList());
    }

    @Cacheable(value = "sportCenter", key = "#sportCenterId")
    public SportCenterDTO.Basic getSportCenter(Long sportCenterId) {
        SportCenter sportCenter = sportCenterRepository.findById(sportCenterId)
                .orElseThrow(() -> new ResourceNotFoundException("SportCenter not found"));
        return new SportCenterDTO.Basic(sportCenter);
    }

    public Field addFieldToSportCenter(Long sportCenterId, Integer width, Integer length) {
        SportCenter sportCenter = sportCenterRepository.findById(sportCenterId)
                .orElseThrow(() -> new ResourceNotFoundException("SportCenter not found"));

        Authentication authentication = SecurityContextHolder.getContext().getAuthentication();
        String username = authentication.getName();
        User user = userRepository.findByUserUsername(username)
                .orElseThrow(() -> new ResourceNotFoundException("User not found"));

        if (!(user instanceof Owner || user instanceof Admin)) {
            throw new IllegalStateException("User not authorized");
        }

        Field newField = Field.builder()
                .width(width)
                .length(length)
                .build();
        Field savedField = fieldRepository.save(newField);

        sportCenter.addField(savedField);
        sportCenterRepository.save(sportCenter);

        return savedField;
    }

    public boolean addSportCenter(SportCenter sportCenter) {
        sportCenterRepository.save(sportCenter);
        return true;
    }

    public boolean removeSportCenter(Long sportCenterId) {
        Authentication authentication = SecurityContextHolder.getContext().getAuthentication();
        String username = authentication.getName();
        User user = userRepository.findByUserUsername(username)
                .orElseThrow(() -> new ResourceNotFoundException("User not found"));

        SportCenter sportCenter = sportCenterRepository.findById(sportCenterId)
                .orElseThrow(() -> new ResourceNotFoundException("SportCenter not found"));

        if (user instanceof Owner) {
            Owner owner = (Owner) user;
            if (owner.getSportCenters().contains(sportCenter)) {
                sportCenterRepository.deleteById(sportCenterId);
                sportCenterRepository.flush();
                return true;
            }
        } else {
            sportCenterRepository.deleteById(sportCenterId);
            sportCenterRepository.flush();
            return true;
        }
        return false;
    }

    public void removeFieldFromSportCenter(Long sportCenterId, Long fieldId) {
        SportCenter sportCenter = sportCenterRepository.findById(sportCenterId)
                .orElseThrow(() -> new ResourceNotFoundException("SportCenter not found"));

        Authentication authentication = SecurityContextHolder.getContext().getAuthentication();
        String username = authentication.getName();
        User user = userRepository.findByUserUsername(username)
                .orElseThrow(() -> new ResourceNotFoundException("User not found"));

        if (user instanceof Owner) {
            Owner owner = (Owner) user;
            if (!sportCenter.getOwner().equals(owner)) {
                throw new IllegalStateException("User not authorized");
            }
        }

        sportCenter.getFields().removeIf(field -> field.getField_id().equals(fieldId));
        sportCenterRepository.save(sportCenter);
    }

    public boolean fillField() {
        for (int i = 1; i < 40; i++) {
            Owner owner = Owner.builder()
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
            userRepository.save(owner);
            SportCenter sportCenter = SportCenter.builder()
                    .name("Luzanky")
                    .fields(new ArrayList<>())
                    .address(Address.builder()
                            .street("Main Street")
                            .houseNumber("123")
                            .city("New York")
                            .postalCode("10001")
                            .build())
                    .owner(owner).build();

            sportCenterRepository.save(sportCenter);
            owner.addSportCenter(sportCenter);
            userRepository.save(owner);

            Field field1 = Field.builder().width(250).length(250).sportCenter(sportCenter).build();
            Field field2 = Field.builder().width(200).length(220).sportCenter(sportCenter).build();
            Field field3 = Field.builder().width(150).length(200).sportCenter(sportCenter).build();

            fieldRepository.save(field1);
            fieldRepository.save(field2);
            fieldRepository.save(field3);
        }
        return true;
    }
}
