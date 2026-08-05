package com.learn.spring_security.controller;

import com.learn.spring_security.dto.AuthRequest;
import com.learn.spring_security.enums.Role;
import com.learn.spring_security.jwtAuthentication.JwtService;
import com.learn.spring_security.repository.UserRepository;
import com.learn.spring_security.entity.UserEntity;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/users")
public class UserController {

    @Autowired
    private UserRepository userRepository;

    @Autowired
    private PasswordEncoder passwordEncoder;

    @Autowired
    private AuthenticationManager authenticationManager;

    @Autowired
    private JwtService jwtService;

    @PostMapping("/save")
    public void saveByUsernameAndPassword(@RequestParam String username,  @RequestParam String password, @RequestParam Role role) {

        UserEntity user = new UserEntity();
        user.setUsername(username);
        user.setPassword(passwordEncoder.encode(password));
        user.setRole(role);

        userRepository.save(user);

    }

    @PostMapping("/authenticate")
    public String authenticate(@RequestBody AuthRequest authRequest) {

        Authentication authenticate = authenticationManager.authenticate(
                new UsernamePasswordAuthenticationToken(authRequest.getUsername(), authRequest.getPassword())
        );

        if (authenticate.isAuthenticated()) {
            String role=authenticate.getAuthorities().iterator().next().getAuthority().replace("ROLE_","");
            return jwtService.generateToken(authRequest.getUsername(), role);
        }
        return null;

    }
}
