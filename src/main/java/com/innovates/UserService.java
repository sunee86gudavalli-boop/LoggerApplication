package com.innovates;


import java.util.List;

import org.springframework.stereotype.Service;

@Service
public class UserService {

    private UserRepository userRepository;

    public UserService(UserRepository userRepository) {
        this.userRepository = userRepository;
    }

    public UserEntity addUser(UserEntity user) {
        return userRepository.save(user);
    }

    public UserEntity getUser(Integer id) {
        return userRepository.findById(id).orElse(null);
    }

    public List<UserEntity> addAllUsers(List<UserEntity> users) {
        userRepository.saveAll(users);
        return users;
    }

    public List<UserEntity> getAllUsers() {
        return userRepository.findAll();
    }   
}
