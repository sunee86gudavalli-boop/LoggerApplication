package com.innovates;

import org.springframework.stereotype.Repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

@Repository
public interface UserRepository extends JpaRepository<UserEntity, Integer> {
    public UserEntity findByEmail(String email);
    
    @Query("FROM UserEntity")
    public List<UserEntity> findAllUsers();

    @Query("SELECT u FROM UserEntity u WHERE u.name LIKE 'S%'")
    List<UserEntity> findNamesStartingWithS();

    // @Query(value = "SELECT * FROM users WHERE name LIKE 'S%'", nativeQuery = true)
    // List<UserEntity> findNamesStartingWithS();      

    // @Query(value = "SELECT * FROM users WHERE age < 18", nativeQuery = true)
    // List<UserEntity> findUsersWithAgeLessThan18();
} 
