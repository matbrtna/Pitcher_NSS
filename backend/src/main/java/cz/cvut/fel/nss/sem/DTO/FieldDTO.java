package cz.cvut.fel.nss.sem.DTO;

import cz.cvut.fel.nss.sem.entities.Fields.Field;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;
import java.util.stream.Collectors;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class FieldDTO {
    private Long fieldId;
    private Integer width;
    private Integer length;
    private List<RatingDTO> ratings;
    private ReservationCalendarDTO reservationCalendar;

    @Data
    @AllArgsConstructor
    @NoArgsConstructor
    public static final class Id {
        private Long fieldId;
    }

    @Data
    public static final class Basic {
        private Long fieldId;
        private Integer width;
        private Integer length;
        private Integer hourRate;

        public Basic(Field field) {
            this.fieldId = field.getField_id();
            this.width = field.getWidth();
            this.length = field.getLength();
            this.hourRate = field.getHourRate();
        }
    }

    @Data
    @AllArgsConstructor
    @NoArgsConstructor
    public static final class Detailed {
        private Long fieldId;
        private Integer width;
        private Integer length;
        private Integer hourRate;
//        private List<RatingDTO> ratings;
        private ReservationCalendarDTO reservationCalendar;

        public Detailed(Field field) {
            this.fieldId = field.getField_id();
            this.width = field.getWidth();
            this.length = field.getLength();
//            this.ratings = field.getRatings().stream()
//                    .map(RatingDTO::new)
//                    .collect(Collectors.toList());
            this.reservationCalendar = new ReservationCalendarDTO(field.getReservationCalendar());
            this.hourRate = field.getHourRate();
        }
    }
}
