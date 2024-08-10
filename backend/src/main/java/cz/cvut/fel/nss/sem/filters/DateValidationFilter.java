package cz.cvut.fel.nss.sem.filters;

import cz.cvut.fel.nss.sem.entities.reservation.Reservation;
import java.time.LocalDateTime;
import java.time.LocalTime;
import java.time.temporal.ChronoUnit;

public class DateValidationFilter implements Filter<Reservation> {

    @Override
    public Reservation execute(Reservation input) throws Exception {
        //todo dodelat Aby tohle fungovalo jak ma
        if (input.getStartDateHour() == null || input.getEndDateHour() == null) {
            throw new Exception("Datum nebo čas rezervace je neplatné!");
        }

        LocalDateTime startDate = input.getStartDateHour();
        LocalDateTime endDate = input.getEndDateHour();

        // Zkontrolujeme, zda jsou oba termíny nastaveny na celé hodiny
        if (!startDate.toLocalTime().equals(LocalTime.MIDNIGHT)
                || !endDate.toLocalTime().equals(LocalTime.MIDNIGHT)) {
            throw new Exception("Datum a čas rezervace musí být nastaveny na celé hodiny!");
        }

        long diffInMinutes = ChronoUnit.MINUTES.between(startDate, endDate);

        // Zkontrolujeme, zda je rozdíl mezi startem a endem delitelný 60, což by znamenalo, že je rozdíl na celé hodiny
        if (diffInMinutes < 60 ) {
            throw new Exception("Zvolene datum a cas od sebe jsou mene nez hodinu!"); // Časové rozpětí je neplatné
        }
        if(diffInMinutes % 60 != 0){
            throw new Exception("Zvolene datum a cas nejsou nastavene na cele hodiny!"); // Časové rozpětí je neplatné
        }
        return input;
    }
}
