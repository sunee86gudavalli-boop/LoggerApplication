package com.innovates;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.autoconfigure.security.SecurityProperties.User;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import lombok.extern.slf4j.Slf4j;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestParam;



@RestController
@RequestMapping("/logger")
@Slf4j
public class UserController {

    private final UserRepository userRepository;

    UserService userService;

    public UserController(UserService userService, UserRepository userRepository) {
        this.userService = userService;
        this.userRepository = userRepository;
    }


    @GetMapping("/log")
    public String log() {
        // Log some information here
        log.info("Logging information from LoggerController");
        log.warn("This is a warning message");
        return "Information logged successfully!";
    }

    @PostMapping("/addUser")
    public ResponseEntity<UserEntity> addUser(@RequestBody UserEntity user) {
        log.info("Before Adding user: {}");
        // Here you would typically call a service to save the user to the database
        // For demonstration, we will just return the user object
        if(userRepository.findByEmail(user.getEmail()) != null){
            log.error("User with email: {} already exists. Cannot add user: {}", user.getEmail(), user);
            throw new ExistedUserException("User with email: " + user.getEmail() + " already exists. Cannot add user");
        }
        if(user.getAge()<18){
            log.error("User age is " + user.getAge() + " which is less than 18. Cannot add user: {}", user);
            throw new AgeLessThan18Exception("User age is " + user.getAge() + " which is less than 18. Cannot add user"); 
        }
        UserEntity userData = userService.addUser(user);
        log.info("After Adding user: {}", userData);
        return new ResponseEntity<UserEntity>(userData, org.springframework.http.HttpStatus.CREATED);
    }

    @GetMapping("/getUser/{id}")
    public ResponseEntity<?> getUser(@PathVariable Integer id) {
        log.info("Fetching user with ID: {}", id);
        Optional<UserEntity> user = Optional.ofNullable(userService.getUser(id));
        if (!user.isPresent()) {
            return new ResponseEntity<UserEntity>(org.springframework.http.HttpStatus.NOT_FOUND);
        }
        log.info("Found user: {}", user.get());
        return new ResponseEntity<UserEntity>(user.get(), org.springframework.http.HttpStatus.OK);
    }

    @PostMapping("/addAllUsers")
    public ResponseEntity<?> postAllUsers(@RequestBody List<UserEntity> users) {
        log.info("Received list of users: {}", users);
        List<UserEntity> savedUsers = userService.addAllUsers(users);
        log.info("Saved users: {}", savedUsers);
        return new ResponseEntity<List<UserEntity>>(savedUsers, org.springframework.http.HttpStatus.CREATED);
    }

    @GetMapping("/getAllUsers")
    public List<UserEntity> getAllUsers() {
        // return userRepository.findAllUsers();
        return userService.getAllUsers();
    }

    @PutMapping("/updateUser/{id}")
    public ResponseEntity<?> updateUser(@PathVariable Integer id, @RequestBody UserEntity user) {
        log.info("Updating user with ID: {}", id);

        UserEntity existingUser = null;

        if(userService.getUser(id) == null) {
            log.error("User with ID: {} not found. Cannot update user.", id);
            throw new UserNotFoundException("User with ID: " + id + " not found.");
        }
        else{
            log.info("Existing user details: {}", userService.getUser(id));
            existingUser = userService.getUser(id);
            existingUser.setName(user.getName());
            existingUser.setEmail(user.getEmail());
            existingUser.setAge(user.getAge());
            userService.addUser(existingUser);
        }
        log.info("Updated user: {}", existingUser);
        return new ResponseEntity<UserEntity>(existingUser, org.springframework.http.HttpStatus.OK);
    }

    @GetMapping("/findNamesStartingWithS")
    public List<UserEntity> getUsersWithNameS() {
        return userRepository.findNamesStartingWithS();
    }
    

}
