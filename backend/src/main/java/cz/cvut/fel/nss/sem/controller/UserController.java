package cz.cvut.fel.nss.sem.controller;

import cz.cvut.fel.nss.sem.entities.users.User;
import cz.cvut.fel.nss.sem.UserRepository;
import cz.cvut.fel.nss.sem.dto.UserRegistrationRequestDto;
import cz.cvut.fel.nss.sem.entities.users.UserRole;
import cz.cvut.fel.nss.sem.utilities.MessageResponse;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api")
public class UserController {

    @Autowired
    private UserRepository userDetailsService;

    @Autowired
    private PasswordEncoder passwordEncoder;
    @Autowired
    private UserRepository userRepository;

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
