
package com.manoj.Backend.controller;

import com.manoj.Backend.Entity.User;
import com.manoj.Backend.Repository.UserRepository;
import com.manoj.Backend.Request.LoginRequest;
import com.manoj.Backend.Response.AuthResponse;
import com.manoj.Backend.config.JwtProvider;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.web.bind.annotation.*;

import java.util.Optional;

@RestController
@RequestMapping("/api/auth")
public class AuthController {

       @Autowired
       private UserRepository userRepository;

       @Autowired
       private PasswordEncoder passwordEncoder;

       //  Signup
       @PostMapping("/signup")
       public ResponseEntity<AuthResponse> createUserHandler(@RequestBody User user) throws Exception {
//              Optional<User> isUserExist = userRepository.findByEmail(user.getEmail());

              if (userRepository.findByEmail(user.getEmail()).isPresent()) {
                     // Return 400 Bad Request with proper message
                     return ResponseEntity.status(HttpStatus.BAD_REQUEST)
                             .body(new AuthResponse("Email already exists", null));
              }

              // Save new user
              User newUser = new User();
              newUser.setName(user.getName());
              newUser.setEmail(user.getEmail());
              newUser.setPassword(passwordEncoder.encode(user.getPassword()));
              User savedUser = userRepository.save(newUser);

              // Create authentication (use saved user email, not raw password)
              Authentication authentication = new UsernamePasswordAuthenticationToken(savedUser.getEmail(), null);

              // Generate JWT
              String jwt = JwtProvider.generateToken(authentication);

              AuthResponse res = new AuthResponse();
              res.setMessage("Signup successfully");
              res.setJwt(jwt);
              return new ResponseEntity<>(res, HttpStatus.CREATED);
       }

       //  Login
       @PostMapping("/login")
       public ResponseEntity<AuthResponse> login(@RequestBody LoginRequest loginRequest) throws Exception {
              try {
                     String email = loginRequest.getEmail();
                     String password = loginRequest.getPassword();

                     Authentication authentication = authenticate(email, password);
                     String jwt = JwtProvider.generateToken(authentication);

                     AuthResponse res = new AuthResponse();
                     res.setMessage("Login successful");
                     res.setJwt(jwt);

                     return ResponseEntity.ok(res);
              } catch (Exception e) {
                     // Return 401 instead of 500
                     AuthResponse res = new AuthResponse();
                     res.setMessage(e.getMessage());
                     res.setJwt(null);
                     return ResponseEntity.status(HttpStatus.UNAUTHORIZED).body(res);
              }
       }

       // Custom authenticate method
       private Authentication authenticate(String email, String password) throws Exception {
              Optional<User> userOptional = userRepository.findByEmail(email);

              if (userOptional.isEmpty()) {
                     throw new Exception("Email doesn't Exist");
              }

              User user = userOptional.get();

              if (!passwordEncoder.matches(password, user.getPassword())) {
                     throw new Exception("Invalid password");
              }

              // Return authentication object (password should not be exposed)
              return new UsernamePasswordAuthenticationToken(user.getEmail(), null);
       }
}
