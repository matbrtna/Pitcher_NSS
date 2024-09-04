package cz.cvut.fel.nss.sem.DTO;


import cz.cvut.fel.nss.sem.entities.BankAccount;
import cz.cvut.fel.nss.sem.entities.Fields.SportCenter;
import cz.cvut.fel.nss.sem.entities.users.Admin;
import cz.cvut.fel.nss.sem.entities.users.Owner;
import cz.cvut.fel.nss.sem.utilities.CustomGrantedAuthority;
import lombok.extern.slf4j.Slf4j;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.GrantedAuthority;
import cz.cvut.fel.nss.sem.entities.users.Player;
import cz.cvut.fel.nss.sem.entities.users.User;
import lombok.*;

import java.util.Collection;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

@Slf4j
@Data
public class UserDTO {

    @Getter
    @Setter
    public static class Basic {

        private final String username;
        private final String firstName;
        private final String lastName;
        private final Long user_id;


        public Basic(User user) {
            this.username = user.getUsername();
            this.firstName = user.getFirstName();
            this.lastName = user.getLastName();
            this.user_id = user.getUser_id();

        }

        public Basic(Owner owner) {
            this.username = owner.getUsername();
            this.firstName = owner.getFirstName();
            this.lastName = owner.getLastName();
            this.user_id = owner.getUser_id();
        }

        public Basic(Player player) {
            this.username = player.getUsername();
            this.firstName = player.getFirstName();
            this.lastName = player.getLastName();
            this.user_id = player.getUser_id();
        }
    }

    @Getter
    @Setter
    public static class Auth {
        private Long id;
        private String username;
        private String email;
        private String password;
        private Collection<CustomGrantedAuthority> authorities;

        public Auth(User user) {
            this.id = user.getUser_id();
            this.username = user.getUsername();
            this.email = user.getMailAddress();
            this.password = user.getPassword();
            this.authorities = user.getAuthorities();
        }

//             public Collection<? extends GrantedAuthority> getAuthorities() {
//            return authorities;
//        }

    }

    @Getter
    public static class Authorized {
        private final String username;
        private final String firstName;
        private final String lastName;
        private final Long user_id;
        private final String type;
        private final String token;

        public Authorized(User user, String token) {
            this.username = user.getUsername();
            this.firstName = user.getFirstName();
            this.lastName = user.getLastName();
            this.user_id = user.getUser_id();
            this.type = user.getClass().getSimpleName();
            this.token = token;
        }

    }

    @Getter
    @Data
    public static class Detailed {
        private final String username;
        private final String firstName;
        private final String lastName;
        private final Long user_id;
        private final String email;
        private final String type;
        private final String phoneNumber;
        private final String phoneCode;
        private ReservationCalendarDTO calendar = null;
        private List<SportCenterDTO.Basic> sportCenters = null;
        private BankAccount bankAccount = null;
        private AddressDTO address = null; // Přidání adresy, pokud je potřeba

        // Konstruktor pro generického User
        public Detailed(User user) {
            this.username = user.getUsername();
            this.firstName = user.getFirstName();
            this.lastName = user.getLastName();
            this.user_id = user.getUser_id();
            this.email = user.getMailAddress();
            this.type = user.getClass().getSimpleName();
            this.phoneNumber = user.getPhoneNumber();
            this.phoneCode = user.getPhoneCode();
        }

        public Detailed(Owner owner) {
            this.firstName = owner.getFirstName();
            this.username = owner.getUsername();
            this.lastName = owner.getLastName();
            this.user_id = owner.getUser_id();
            this.email = owner.getMailAddress();
            this.phoneNumber = owner.getPhoneNumber();
            log.info("owner");
            this.phoneCode = owner.getPhoneCode();
            this.type = owner.getClass().getSimpleName();

            this.sportCenters = owner.getSportCenters().stream()
                    .map(SportCenterDTO.Basic::new)  // Předpokládáme, že konstruktor Detailed přijímá SportCenter
                    .collect(Collectors.toList());
        }

        public Detailed(Player player) {
            this.username = player.getUsername();
            this.firstName = player.getFirstName();
            this.lastName = player.getLastName();
            this.phoneNumber = player.getPhoneNumber();
            this.phoneCode = player.getPhoneCode();
            this.user_id = player.getUser_id();
            this.email = player.getMailAddress();
            this.type = player.getClass().getSimpleName();
            this.calendar = new ReservationCalendarDTO(player.getReservationCalendar());
        }
    }
}
