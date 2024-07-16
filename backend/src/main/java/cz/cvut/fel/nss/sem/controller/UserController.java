package cz.cvut.fel.nss.sem.controller;

import cz.cvut.fel.nss.sem.entities.users.User;
import cz.cvut.fel.nss.sem.repository.UserRepository;
import cz.cvut.fel.nss.sem.utilities.MessageResponse;
import org.hibernate.annotations.Parameter;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/api/users")
public class UserController {

//    @Autowired
//    private PasswordEncoder passwordEncoder;
    @Autowired
    private UserRepository userRepository;

    @CrossOrigin
    @RequestMapping(params = "id")
    public Optional<User> getUserById(@RequestParam Long id){
        return userRepository.findById(id);
    }

    @CrossOrigin
    @GetMapping
    public List<User> getAllUsers(){
        List<User> users = userRepository.findAll();
        return users;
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
