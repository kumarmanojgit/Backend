package com.manoj.Backend.service.implUser;

import com.manoj.Backend.Entity.User;
import com.manoj.Backend.Repository.UserRepository;
import com.manoj.Backend.service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Service
public class UserServiceImpl implements UserService {

    @Autowired
    private UserRepository userRepository;

    @Autowired
    private PasswordEncoder passwordEncoder;

    @Override
    public User UserSignupDetails(User user) throws Exception {
        Optional<User> exists = userRepository.findByEmail(user.getEmail());
        if (exists.isPresent()) throw new Exception("Email already exists");

        user.setPassword(passwordEncoder.encode(user.getPassword()));
        return userRepository.save(user);
    }

    @Override
    public User UserLoginDetails(String email, String password) throws Exception {
        Optional<User> userOpt = userRepository.findByEmail(email);
        if (userOpt.isEmpty()) throw new Exception("User not found");

        User user = userOpt.get();
        if (!passwordEncoder.matches(password, user.getPassword()))
            throw new Exception("Invalid password");

        return user;
    }
}
