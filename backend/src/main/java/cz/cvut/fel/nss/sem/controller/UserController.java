//package cz.cvut.fel.nss.sem.controller;
//
//import cz.cvut.fel.nss.sem.repository.UserRepository;
//import org.springframework.beans.factory.annotation.Autowired;
//import org.springframework.security.crypto.password.PasswordEncoder;
//import org.springframework.web.bind.annotation.RequestMapping;
//import org.springframework.web.bind.annotation.RestController;
//
//@RestController
//@RequestMapping("/api")
//public class UserController {
//
//    @Autowired
//    private UserRepository userDetailsService;
//
////    @Autowired
////    private PasswordEncoder passwordEncoder;
//    @Autowired
//    private UserRepository userRepository;
//
////    @PostMapping("/register")
////    public ResponseEntity<?> register(@RequestBody UserRegistrationRequestDto registrationRequest){
////        if(userRepository.existsByUsername(registrationRequest.getUsername())){
////            return ResponseEntity.badRequest().body(new MessageResponse("Error: Username is already taken"));
////        }
////    }
////
////    public User createUser(UserRegistrationRequestDto registrationRequest, UserRole role){
////        User newUser = new User();
////        newUser.setFirstName(registrationRequest.getFirstName());
////
////    }
//}
