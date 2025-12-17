package com.ra.demo.service;

import com.ra.demo.model.dto.UserDTO;
import com.ra.demo.model.entity.Role;
import com.ra.demo.model.entity.User;
import com.ra.demo.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Lazy;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

@Service
@Lazy
public class UserService {
    @Autowired
    private UserRepository userRepository;

    @Autowired
    private RoleService roleService;

    private final PasswordEncoder passwordEncoder = new BCryptPasswordEncoder();

    public User getUsername(String username) {
        return userRepository.findByUsername(username);
    }

    public User register(UserDTO userDTO) {
        User userExist = userRepository.findByUsername(userDTO.getUsername());
        if (userExist != null) {
            return null;
        } else {
            Role role = roleService.findByRoleName("user");
            User newUser = User
                    .builder()
                    .username(userDTO.getUsername())
                    .password(passwordEncoder.encode(userDTO.getPassword()))
                    .role(role)
                    .build();
            try{
                return userRepository.save(newUser);
            }catch (Exception e){
                e.printStackTrace();
                return null;
            }
        }
    }
}
