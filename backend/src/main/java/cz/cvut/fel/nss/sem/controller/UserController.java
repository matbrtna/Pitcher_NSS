package cz.cvut.fel.nss.sem.controller;

import cz.cvut.fel.nss.sem.DTO.UserDTO;
import cz.cvut.fel.nss.sem.entities.Address;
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
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;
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
    public ResponseEntity<Boolean> registerPlayer(@RequestBody Player player) {

        Optional<User> collidingUser = userRepository.findByUserUsername(player.getUsername());
        if (collidingUser.isPresent()) {
            throw new IllegalArgumentException("User with this username already exists");
        }


        Player collidingPlayer = playerRepository.findByPlayerEmail(player.getMailAddress());
        if (collidingPlayer != null) {
            throw new IllegalArgumentException("Player with this email already exists");
        }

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
    public ResponseEntity<Boolean> registerOwner(@RequestBody Owner owner) {

        Optional<User> collidingUser = userRepository.findByUserUsername(owner.getUsername());
        if (collidingUser.isPresent()) {
            throw new IllegalArgumentException("User with this username already exists");
        }


        Owner collidingOwner = ownerRepository.findByOwnerEmail(owner.getMailAddress());
        if (collidingOwner != null) {
            throw new IllegalArgumentException("Owner with this email already exists");
        }

        owner.setPassword(passwordEncoder.encode(owner.getPassword()));
        ownerRepository.save(owner);

        return ResponseEntity.ok(true);
    }

    @CrossOrigin
    @PostMapping("/fill")
    public ResponseEntity<Boolean> fillDB() {
        Address address = new Address("Main Street", "123", "Springfield", "12345");
        Address billingAddress = new Address("Elm Street", "456", "Shelbyville", "54321");
        Player player = new Player(
                (long) 4,                      // id
                "John",                  // firstName
                "Doe",                   // lastName
                "peterpan",               // username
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

    @PostMapping("/generateToken")
    public String authenticateAndGetToken(@RequestBody AuthRequest authRequest) {
            log.info("jedeme generateToken");
            Authentication authentication = authenticationManager.authenticate(
                    new UsernamePasswordAuthenticationToken(authRequest.getUsername(), authRequest.getPassword())
            ); //TODO toto hlasi stackoverflow error takze je nekde nekonecna rekurze

            log.info("jedeme daaale");

            if (authentication.isAuthenticated()) {
                User user = (User) authentication.getPrincipal(); // získání autentizovaného uživatele
                UserDTO.Auth userDetails = new UserDTO.Auth(user); // vytvoření instance Auth s autoritami
                return jwtService.generateToken(userDetails.getUsername()); // token může obsahovat username
            } else {
                throw new UsernameNotFoundException("Invalid user request!");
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
