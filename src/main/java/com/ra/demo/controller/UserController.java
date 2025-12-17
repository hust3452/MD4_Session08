package com.ra.demo.controller;

import com.ra.demo.model.dto.UserDTO;
import com.ra.demo.model.entity.User;
import com.ra.demo.service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/user/profile")
public class UserController {
    @Autowired
    private UserService userService;

    @PostMapping("/register")
    public ResponseEntity<?> register(@RequestBody UserDTO userDTO) {
        User user = userService.register(userDTO);
        if (user == null) {
            return new ResponseEntity<>(user, HttpStatus.CREATED);
        }else {
            return new ResponseEntity<>("Register Fail", HttpStatus.BAD_REQUEST);
        }
    }
}
