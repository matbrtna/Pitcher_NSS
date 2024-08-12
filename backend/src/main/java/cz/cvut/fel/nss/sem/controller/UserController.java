package cz.cvut.fel.nss.sem.controller;

import cz.cvut.fel.nss.sem.DTO.ReservationDTO;
import cz.cvut.fel.nss.sem.DTO.UserDTO;
import cz.cvut.fel.nss.sem.entities.reservation.Reservation;
import cz.cvut.fel.nss.sem.entities.users.Owner;
import cz.cvut.fel.nss.sem.entities.users.Player;
import cz.cvut.fel.nss.sem.entities.users.User;
import cz.cvut.fel.nss.sem.repository.UserRepository;
import cz.cvut.fel.nss.sem.utilities.MessageResponse;
import org.apache.kafka.common.errors.ResourceNotFoundException;
import org.hibernate.annotations.Parameter;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

@RestController
@RequestMapping("/api/users")
public class UserController {

//    @Autowired
//    private PasswordEncoder passwordEncoder;
    @Autowired
    private UserRepository userRepository;

    @CrossOrigin
    @RequestMapping("/{id}")
    public ResponseEntity<UserDTO.Detailed> getUserById(@PathVariable Long id){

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

        return ResponseEntity.ok( new UserDTO.Detailed(user));
    }

    @CrossOrigin
    @GetMapping
    public ResponseEntity<List<UserDTO.Basic>> fetchUsers() {
        // Získání seznamu rezervací z repository
        List<User> users = userRepository.findAll();;

        // Převedení seznamu rezervací na seznam DTO
        List<UserDTO.Basic> ret = users.stream()
                .map(UserDTO.Basic::new)
                .collect(Collectors.toList());
        return ResponseEntity.ok(ret);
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
