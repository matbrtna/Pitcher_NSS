package cz.cvut.fel.nss.sem.controller;

import cz.cvut.fel.nss.sem.DTO.PlayerDTO;
import cz.cvut.fel.nss.sem.DTO.UserDTO;
import cz.cvut.fel.nss.sem.entities.Address;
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
import netscape.javascript.JSObject;
import org.apache.kafka.common.errors.ResourceNotFoundException;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.security.core.userdetails.UserDetails;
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

    //    @Autowired
//    private PasswordEncoder passwordEncoder;
    @Autowired
    private JwtService jwtService;

    @Autowired
    private AuthenticationManager authenticationManager;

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
        User user= userRepository.findByUserUsername(username).orElse(null);
        if (user == null) {
            return ResponseEntity.notFound().build();
        }
        return ResponseEntity.ok(new UserDTO.Detailed(user));
    }


    @PreAuthorize("hasAuthority('ROLE_PLAYER') || hasAuthority('ROLE_OWNER')")
    @CrossOrigin
    @RequestMapping("/auth/reservationCalendar")
    public ResponseEntity<ReservationCalendar> showCalendar(@AuthenticationPrincipal UserDTO.Auth userDetails) {
        String username = userDetails.getUsername();
        Player player= playerRepository.findByPlayerUsername(username);
        // Zde můžete pracovat s username, například pro logiku zobrazení kalendáře

        return ResponseEntity.ok(player.getReservationCalendar());
    }


    @PreAuthorize("hasAnyAuthority('ROLE_ADMIN')")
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
        ;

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

        Optional<User> collidingUser = userRepository.findByUserUsername(username);
        if (collidingUser.isPresent()) {
            throw new IllegalArgumentException("User with this username already exists");
        }


        Player collidingPlayer = playerRepository.findByPlayerEmail(email);
        if (collidingPlayer != null) {
            throw new IllegalArgumentException("Player with this email already exists");
        }


        Address address = new Address(null, null, null, null);
        Address billingAddress = new Address(null, null, null, null);

        if (username.length()<5 || username.length()>32) {
            return ResponseEntity.badRequest().body(false);
        }

        final String EMAIL_REGEX = "^[\\w._%+-]+@[\\w.-]+\\.[a-zA-Z]{2,}$";
        Pattern pattern = Pattern.compile(EMAIL_REGEX);


        Matcher matcher = pattern.matcher(email);

        if (!matcher.matches()) {
            return ResponseEntity.badRequest().body(false);
        }

        Player player = new Player(Long.valueOf(1), null, null, username, password, address, email, null, null, billingAddress);
        player.setPassword(passwordEncoder.encode(player.getPassword()));
        playerRepository.save(player);

        return ResponseEntity.ok(true);
    }


    @CrossOrigin
    @PostMapping("/user-login")
    public ResponseEntity<Boolean> userLogin(@RequestParam String username, @RequestParam String password) {

        User user = userRepository.findByUserUsername(username)
                .orElseThrow(() -> new ResourceNotFoundException("User with this username was not found"));

        if (!passwordEncoder.matches(password, user.getPassword())) {
            return ResponseEntity.ok(false);
        }
        return ResponseEntity.ok(true);
    }


    @CrossOrigin
    @PostMapping("/owner-registration")
    public ResponseEntity<Boolean> registerOwner(@RequestParam String username, @RequestParam String password,
                                                 @RequestParam String email, @RequestParam String firstName,
                                                 @RequestParam String lastName, @RequestParam String phoneNumber,
                                                 @RequestParam String city, @RequestParam String street,
                                                 @RequestParam String postalCode, @RequestParam String houseNumber,
                                                 @RequestParam String phoneCode, @RequestParam String billingCity,
                                                 @RequestParam String billingStreet, @RequestParam String billingPostalCode,
                                                 @RequestParam String billingHouseNumber) {

        Optional<User> collidingUser = userRepository.findByUserUsername(username);
        if (collidingUser.isPresent()) {
            throw new IllegalArgumentException("User with this username already exists");
        }

        Owner collidingOwner = ownerRepository.findByOwnerEmail(email);
        if (collidingOwner != null) {
            throw new IllegalArgumentException("Owner with this email already exists");
        }

        Address address = new Address(city, street, houseNumber, postalCode);
        Address billingAddress = new Address(billingCity, billingStreet, billingHouseNumber, billingPostalCode);
        Owner owner = new Owner(Long.valueOf(1), firstName, lastName, username, passwordEncoder.encode(password), address, email, phoneNumber, phoneCode, billingAddress);


//        owner.setPassword(passwordEncoder.encode(owner.getPassword()));
        ownerRepository.save(owner);

        return ResponseEntity.ok(true);
    }
//   curl -X POST http://localhost:8081/api/users/generateToken -H "Content-Type: application/json" -d '{"username":"admin", "password":"heslo123"}'
//curl -X GET "http://localhost:8081/users/auth/profilePage" -H "Authorization: 'Bearer eyJhbGciOiJIUzI1NiJ9.eyJzdWIiOiJhZG1pbiIsImlhdCI6MTcyNDc1NzgyNCwiZXhwIjoxNzI0NzU5NjI0fQ.NWoj1LrCxpV1iKBvxmrnEiQGTnJDHDJYnLDEI3dHWcY'"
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

    @CrossOrigin
    @PostMapping("/generate-token")
    public UserDTO.Authorized authenticateAndGetToken(@RequestBody AuthRequest authRequest) {
        User userPre = userRepository.findByUserUsername(authRequest.getUsername()).get();
//            log.info("jedeme generateToken");
        log.info("authorities: {}", userPre.getAuthorities().toString());
        if (passwordEncoder.matches(authRequest.getPassword(), userPre.getPassword())) {
            UsernamePasswordAuthenticationToken auth = new UsernamePasswordAuthenticationToken(authRequest.getUsername(), authRequest.getPassword(), userPre.getAuthorities());

            log.info(auth.toString());

            if (auth.isAuthenticated()) {
//                User user = (User) auth.getPrincipal(); // získání autentizovaného uživatele
                UserDTO.Auth userDetails = new UserDTO.Auth(userPre); // vytvoření instance Auth s autoritami
                String token= jwtService.generateToken(userDetails.getUsername(), userDetails.getId()); // token může obsahovat username
                UserDTO.Authorized user = new UserDTO.Authorized(userPre, token);
                return user;
            } else {
                throw new UsernameNotFoundException("Invalid user request!");
            }
        } else {
            throw new IllegalArgumentException("Wrong password");
        }

    }


//    @PostMapping("/register")
//    public ResponseEntity<?> register(@RequestBody UserRegistrationRequestDto registrationRequest){
//        if(userRepository.existsByUsername(registrationRequest.getUsername())){
//            return ResponseEntity.badRequest().body(new MessageResponse("Error: Username is already taken"));
//        }
//    }
//
//    public User createUser(UserRegistrationRequestDto registrationRequest, UserRole role){
//        User newUser = new User();
//        newUser.setFirstName(registrationRequest.getFirstName());
//
//    }
}
