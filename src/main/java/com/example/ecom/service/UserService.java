package com.example.ecom.service;

import com.example.ecom.dto.ChangePasswordRequest;
import com.example.ecom.exception.ResourceNotFoundException;
import com.example.ecom.model.User;
import com.example.ecom.repository.UserRepository;
import lombok.Data;
import lombok.RequiredArgsConstructor;
import org.springframework.security.authentication.BadCredentialsException;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
@Data
public class UserService {

    private final UserRepository userRepository;

    private final PasswordEncoder passwordEncoder;

    public User registerUser(User user) {

        if (userRepository.findByEmail(user.getEmail()).isPresent()) {

            throw new ResourceNotFoundException("Email already Present");
        } else {

            String encode = passwordEncoder.encode(user.getPassword());

            //user.setPassword(passwordEncoder.encode(user.getPassword()));

            user.setRole(User.Role.USER);
            user.setPassword(encode);
        }

        return userRepository.save(user);

    }

    public User getUserByEmail(String email) {

        return userRepository.findByEmail(email).orElseThrow(() -> new ResourceNotFoundException("User Not Found"));

    }

    public void changePassword(String email, ChangePasswordRequest request) {
        User user = getUserByEmail(email);
        if (!passwordEncoder.matches(request.getCurrentPassword(), user.getPassword())) {

            throw new BadCredentialsException("Current Password is incorrect");

        }
        user.setPassword(passwordEncoder.encode(request.getCurrentPassword()));

        userRepository.save(user);

    }

}
