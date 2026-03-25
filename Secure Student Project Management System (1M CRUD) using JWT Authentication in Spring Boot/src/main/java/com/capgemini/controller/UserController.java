package com.capgemini.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.capgemini.model.entity.Student;
import com.capgemini.model.security.JwtUtil;
import com.capgemini.model.service.UserService;
@RestController
@RequestMapping("/auth")
public class UserController {

    @Autowired
    private UserService userService;

    @Autowired
    private AuthenticationManager authenticationManager;

    @Autowired
    private JwtUtil jwtUtil;

    // ✅ Register
    @PostMapping("/register")
    public Student register(@RequestBody Student student) {
        return userService.saveUser(student);
    }

    // ✅ Login
    @PostMapping("/login")
    public String login(@RequestBody Student student) {

        authenticationManager.authenticate(
                new UsernamePasswordAuthenticationToken(
                        student.getEmail(),
                        student.getPassword()
                )
        );

        return jwtUtil.generateToken(student.getEmail());
    }
}
