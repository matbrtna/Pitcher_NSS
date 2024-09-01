package cz.cvut.fel.nss.sem.controller;

import cz.cvut.fel.nss.sem.DTO.PlayerDTO;
import cz.cvut.fel.nss.sem.DTO.UserDTO;
import cz.cvut.fel.nss.sem.entities.Address;
import cz.cvut.fel.nss.sem.entities.BankAccount;
import cz.cvut.fel.nss.sem.entities.reservation.ReservationCalendar;
import cz.cvut.fel.nss.sem.entities.users.Owner;
import cz.cvut.fel.nss.sem.entities.users.Player;
import cz.cvut.fel.nss.sem.entities.users.User;
import cz.cvut.fel.nss.sem.repository.OwnerRepository;
import cz.cvut.fel.nss.sem.repository.PlayerRepository;
import cz.cvut.fel.nss.sem.repository.UserRepository;
import cz.cvut.fel.nss.sem.utilities.AuthRequest;
import cz.cvut.fel.nss.sem.utilities.JwtService;
import lombok.extern.slf4j.Slf4j;
import org.apache.kafka.common.errors.ResourceNotFoundException;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.web.bind.annotation.*;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import java.util.stream.Collectors;

@RestController
@RequestMapping("/api/users")
@Slf4j
public class UserController {

    @Autowired
    private JwtService jwtService;

    @Autowired
    private UserRepository userRepository;

    @Autowired
    private PlayerRepository playerRepository;
    @Autowired
    private OwnerRepository ownerRepository;

    @Autowired
    private PasswordEncoder passwordEncoder;


    @PreAuthorize("hasAuthority('ROLE_PLAYER') || hasAuthority('ROLE_OWNER')")
    @CrossOrigin
    @RequestMapping("/auth/profilePage")
    public ResponseEntity<UserDTO.Detailed> home(@AuthenticationPrincipal UserDTO.Auth userDetails) {
        String username = userDetails.getUsername();
        User user = userRepository.findByUserUsername(username).orElse(null);
        if (user == null) {
            return ResponseEntity.notFound().build();
        }
        return ResponseEntity.ok(new UserDTO.Detailed(user));
    }


    @PreAuthorize("hasAuthority('ROLE_PLAYER') || hasAuthority('ROLE_OWNER') || hasAuthority('ROLE_ADMIN')")
    @CrossOrigin
    @RequestMapping("/auth/updateProfile")
    public ResponseEntity<UserDTO.Detailed> update(@RequestBody Player playerDetails) {
        String username = playerDetails.getUsername();
        User user = userRepository.findByUserUsername(username).orElse(null);
        if (user == null) {
            return ResponseEntity.notFound().build();
        }

        if (!(user instanceof Player)) {
            return ResponseEntity.badRequest().build();
        }

        Player player = (Player) user;

        // Aktualizace údajů hráče
        player.setFirstName(playerDetails.getFirstName());
        player.setLastName(playerDetails.getLastName());
        player.setMailAddress(playerDetails.getMailAddress());
        player.setPhoneNumber(playerDetails.getPhoneNumber());

        // Aktualizace bankovního účtu
        if (playerDetails.getBankAccount() != null) {
            player.setBankAccount(playerDetails.getBankAccount());
        }

        // Aktualizace kalendáře rezervací
        if (playerDetails.getReservationCalendar() != null) {
            player.setReservationCalendar(playerDetails.getReservationCalendar());
        }

        // Uložení změn
        userRepository.save(player);

        return ResponseEntity.ok(new UserDTO.Detailed(player));
    }


    @PreAuthorize("hasAuthority('ROLE_PLAYER') || hasAuthority('ROLE_OWNER')")
    @CrossOrigin
    @RequestMapping("/auth/reservationCalendar")
    public ResponseEntity<ReservationCalendar> showCalendar(@AuthenticationPrincipal UserDTO.Auth userDetails) {
        String username = userDetails.getUsername();
        Player player = playerRepository.findByPlayerUsername(username);

        return ResponseEntity.ok(player.getReservationCalendar());
    }


    @PreAuthorize("hasAnyAuthority('ROLE_ADMIN') || hasAuthority('ROLE_OWNER') || hasAuthority('ROLE_PLAYER')")
    @CrossOrigin
    @RequestMapping("/{id}")
    public ResponseEntity<UserDTO.Detailed> getUserById(@PathVariable Long id) {

        User user = userRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("User not found"));

        if (user.getClass() == Player.class) {
            Player player = (Player) user;
            return ResponseEntity.ok(new UserDTO.Detailed(player));
        }

        if (user.getClass() == Owner.class) {
            Owner owner = (Owner) user;
            return ResponseEntity.ok(new UserDTO.Detailed(owner));
        }

        return ResponseEntity.ok(new UserDTO.Detailed(user));
    }

    @CrossOrigin
    @GetMapping
    public ResponseEntity<List<UserDTO.Basic>> fetchUsers() {
        // Získání seznamu rezervací z repository
        List<User> users = userRepository.findAll();

        // Převedení seznamu rezervací na seznam DTO
        List<UserDTO.Basic> ret = users.stream()
                .map(UserDTO.Basic::new)
                .collect(Collectors.toList());
        return ResponseEntity.ok(ret);
    }


    @CrossOrigin
    @PostMapping("/player-registration")
    public ResponseEntity<Boolean> registerPlayer(@RequestBody Map<String, String> requestData) {
        String username = requestData.get("username");
        String password = requestData.get("password");
        String email = requestData.get("email");

        checkCollidingUser(username);
        checkCollidingPlayerEmail(email);
        checkUserDetailsRegex(username, email);

        Player player = new Player(1L, null, null, username, passwordEncoder.encode(password), null, email, null, null, null);
        playerRepository.save(player);
        return ResponseEntity.ok(true);
    }


    @CrossOrigin
    @PostMapping("/owner-registration")
    public ResponseEntity<Boolean> registerOwner(@RequestBody Map<String, String> requestData) {
        String username = requestData.get("username");
        String password = requestData.get("password");
        String email = requestData.get("email");

        checkCollidingUser(username);
        checkCollidingOwnerEmail(email);
        checkUserDetailsRegex(username, email);

        Owner owner = new Owner(1L, null, null, username, passwordEncoder.encode(password), null, email, null, null, null);
        ownerRepository.save(owner);

        return ResponseEntity.ok(true);
    }

    //   curl -X POST http://localhost:8081/api/users/generateToken -H "Content-Type: application/json" -d '{"username":"admin", "password":"heslo123"}'
//curl -X GET "http://localhost:8081/users/auth/profilePage" -H "Authorization: 'Bearer eyJhbGciOiJIUzI1NiJ9.eyJzdWIiOiJhZG1pbiIsImlhdCI6MTcyNDc1NzgyNCwiZXhwIjoxNzI0NzU5NjI0fQ.NWoj1LrCxpV1iKBvxmrnEiQGTnJDHDJYnLDEI3dHWcY'"

    @CrossOrigin
    @PostMapping("/generate-token")
    public String authenticateAndGetToken(@RequestBody AuthRequest authRequest) {
        User userPre = userRepository.findByUserUsername(authRequest.getUsername()).get();
//            log.info("jedeme generateToken");
        log.info("authorities: {}", userPre.getAuthorities().toString());
        if (passwordEncoder.matches(authRequest.getPassword(), userPre.getPassword())) {
            UsernamePasswordAuthenticationToken auth = new UsernamePasswordAuthenticationToken(authRequest.getUsername(), authRequest.getPassword(), userPre.getAuthorities());

            log.info(auth.toString());

            if (auth.isAuthenticated()) {
                UserDTO.Auth userDetails = new UserDTO.Auth(userPre); // vytvoření instance Auth s autoritami
                return jwtService.generateToken(userDetails.getUsername(), userDetails.getId(), userDetails.getAuthorities()); // token může obsahovat username
            } else {
                throw new UsernameNotFoundException("Invalid user request!");
            }
        } else {
            throw new IllegalArgumentException("Wrong password");
        }

    }

    @CrossOrigin
    @PostMapping("/fill")
    public ResponseEntity<Boolean> fillDB() {
        Address address = new Address("Main Street", "123", "Springfield", "12345");
        Address billingAddress = new Address("Elm Street", "456", "Shelbyville", "54321");
        Player player = new Player(
                17L,                      // id
                "John",                  // firstName
                "Doe",                   // lastName
                "admin",               // username
                passwordEncoder.encode("heslo123"),           // password
                address,                 // address
                "john.doe@example.com",  // mailAddress
                "123456789",             // phoneNumber
                "001",                   // phoneCode
                billingAddress           // billingAddress
        );
        userRepository.save(player);
//        for (int i=0; i<20; i++){
//            if (i%2==0){
//               Player player = new Player(
//                       (long) i,                      // id
//                "John",                  // firstName
//                "Doe",                   // lastName
//                "johndoe",               // username
//                "password123",           // password
//                address,                 // address
//                "john.doe@example.com",  // mailAddress
//                "123456789",             // phoneNumber
//                "001",                   // phoneCode
//                billingAddress           // billingAddress
//        );
//            }else {
//                Owner owner = new Owner(
//                       (long) i,                      // id
//                "John",                  // firstName
//                "Doe",                   // lastName
//                "johndoe",               // username
//                "password123",           // password
//                address,                 // address
//                "john.doe@example.com",  // mailAddress
//                "123456789",             // phoneNumber
//                "001",                   // phoneCode
//                billingAddress           // billingAddress
//        );
//            }
//        }
        return ResponseEntity.ok(true);
    }

    void checkCollidingUser(String username) throws IllegalArgumentException {
        Optional<User> collidingUser = userRepository.findByUserUsername(username);
        if (collidingUser.isPresent()) {
            throw new IllegalArgumentException("User with this username already exists");
        }
    }

    void checkCollidingOwnerEmail(String email) throws IllegalArgumentException {
        Owner collidingOwner = ownerRepository.findByOwnerEmail(email);
        if (collidingOwner != null) {
            throw new IllegalArgumentException("Owner with this email already exists");
        }
    }

    void checkCollidingPlayerEmail(String email) throws IllegalArgumentException {
        Player collidingPlayer = playerRepository.findByPlayerEmail(email);
        if (collidingPlayer != null) {
            throw new IllegalArgumentException("Player with this email already exists");
        }
    }

    void checkUserDetailsRegex(String username, String email) throws IllegalArgumentException {
        if (username.length() < 5 || username.length() > 32) {
            throw new IllegalArgumentException("Username is shorter than 5 or longer than 32 characters");
        }

        final String EMAIL_REGEX = "^[\\w._%+-]+@[\\w.-]+\\.[a-zA-Z]{2,}$";
        Pattern pattern = Pattern.compile(EMAIL_REGEX);

        Matcher matcher = pattern.matcher(email);
        if (!matcher.matches()) {
            throw new IllegalArgumentException("Email is in the wrong format");
        }
    }

}