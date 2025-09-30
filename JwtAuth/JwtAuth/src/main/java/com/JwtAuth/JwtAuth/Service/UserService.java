package com.JwtAuth.JwtAuth.Service;


import com.JwtAuth.JwtAuth.LoginDto.LoginDto;
import com.JwtAuth.JwtAuth.Model.User;
import com.JwtAuth.JwtAuth.Repo.UserRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.BadCredentialsException;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class UserService {

    @Autowired
    private UserRepo userRepo;

    @Autowired
    private PasswordEncoder passwordEncoder;

    @Autowired
    private AuthenticationManager authenticationManager;

    public User signup(User userData){
        userData.setPassword(passwordEncoder.encode(userData.getPassword()));
        return  userRepo.save(userData);
    }

//    public User loginUser(LoginDto loginDto){
//        try {
//            authenticationManager
//                    .authenticate(
//                            new UsernamePasswordAuthenticationToken(
//                                    loginDto.getEmail(),
//                                    loginDto.getPassword()));
//        } catch (BadCredentialsException e) {
//            throw new AuthenticationException("Invalid credentials");
//        }
//
//        return userRepo.findByEmail(loginDto.getEmail()).orElseThrow();
//    }


    public  User loginUser(LoginDto loginDto){
        authenticationManager
                .authenticate(
                        new UsernamePasswordAuthenticationToken(
                                loginDto.getEmail(),
                                loginDto.getPassword()));

        return userRepo.findByEmail(loginDto.getEmail()).orElseThrow();
    }

    public List<User> getAllUsers(){
        return userRepo.findAll();
    }

}
