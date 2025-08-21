package com.project.Telecom.Service;

import java.util.List;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.project.Telecom.Entity.User;
import com.project.Telecom.Exceptions.ResourceNotFoundException;
import com.project.Telecom.Exceptions.UserNotFoundException;
import com.project.Telecom.Repository.UserRepository;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;

@Service
@Transactional
@RequiredArgsConstructor
@Slf4j
public class UserService {
    
    private final UserRepository userRepository;
    
    public User addUser(User user) {
        log.info("Adding new user with email: {}", user.getEmail());
        
        // Check if user with email already exists
        if (userRepository.existsByEmail(user.getEmail())) {
            throw new RuntimeException("User with email " + user.getEmail() + " already exists");
        }
        
        // Check if user with phone already exists
        if (userRepository.existsByPhone(user.getPhone())) {
            throw new RuntimeException("User with phone " + user.getPhone() + " already exists");
        }
        
        User savedUser = userRepository.save(user);
        log.info("User added successfully with ID: {}", savedUser.getId());
        return savedUser;
    }
    
    public User updateUser(Long id, User userDetails) throws ResourceNotFoundException {
        log.info("Updating user with ID: {}", id);
        User user = userRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("User not found with ID: " + id));
        
        user.setName(userDetails.getName());
        user.setEmail(userDetails.getEmail());
        user.setPassword(userDetails.getPassword());
        user.setPhone(userDetails.getPhone());
        user.setRole(userDetails.getRole());
        
        User updatedUser = userRepository.save(user);
        log.info("User updated successfully with ID: {}", updatedUser.getId());
        return updatedUser;
    }

    public List<User> getAllUsers() {
        log.info("Fetching all users");
        List<User> users = userRepository.findAll();
        log.info("Found {} users", users.size());
        return users;
    }
    
    public User getUserById(Long id) throws UserNotFoundException {
        log.info("Fetching user with ID: {}", id);
        return userRepository.findById(id)
                .orElseThrow(() -> new UserNotFoundException("User not found with ID: " + id));
    }
    
    public User getUserByEmail(String email) throws UserNotFoundException {
        log.info("Fetching user with email: {}", email);
        return userRepository.findByEmail(email)
                .orElseThrow(() -> new UserNotFoundException("User not found with email: " + email));
    }
    
    public void deleteUser(Long id) throws UserNotFoundException {
        log.info("Deleting user with ID: {}", id);
        User user = userRepository.findById(id)
                .orElseThrow(() -> new UserNotFoundException("User not found with ID: " + id));
        
        userRepository.delete(user);
        log.info("User deleted successfully with ID: {}", id);
    }
}
