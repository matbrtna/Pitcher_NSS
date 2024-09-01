package cz.cvut.fel.nss.sem.DTO;

import cz.cvut.fel.nss.sem.entities.Address;
import cz.cvut.fel.nss.sem.entities.Fields.SportCenter;
import lombok.*;

import java.util.List;
import java.util.stream.Collectors;

@Data
public class SportCenterDTO {

    @Data
    public static final class Basic {
        private String name;
        private Long sportCenterId;
        private Address address;
        private Long owner; // Assuming you only want owner's ID here
        private List<FieldDTO.Detailed> fields; // Assuming Basic DTO for fields here

        public Basic(SportCenter sportCenter) {
            sportCenterId = sportCenter.getSport_center_id();
            address = sportCenter.getAddress();
            owner = sportCenter.getOwner().getUser_id();
            fields = sportCenter.getFields().stream()
                    .map(FieldDTO.Detailed::new)
                    .collect(Collectors.toList());
            name = sportCenter.getName();
        }
    }

    @Data
    public static final class Detailed {
        private String name;
        private Long sportCenterId;
        private Address address;
        private UserDTO.Detailed owner;
        private List<FieldDTO.Detailed> fields;

        public Detailed(SportCenter sportCenter) {
            sportCenterId = sportCenter.getSport_center_id();
            address = sportCenter.getAddress();
            owner = new UserDTO.Detailed(sportCenter.getOwner());
            fields = sportCenter.getFields().stream()
                    .map(FieldDTO.Detailed::new)
                    .collect(Collectors.toList());
            name=sportCenter.getName();
        }
    }
}