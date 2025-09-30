package com.JwtAuth.JwtAuth.Controller;

import com.JwtAuth.JwtAuth.LoginDto.LoginDto;
import com.JwtAuth.JwtAuth.Model.User;
import com.JwtAuth.JwtAuth.Response.LoginResponse;
import com.JwtAuth.JwtAuth.Service.JwtService;
import com.JwtAuth.JwtAuth.Service.UserService;
import lombok.AllArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import java.util.HashMap;
import java.util.List;

@RestController
@AllArgsConstructor
public class UserController {

    private UserService userService;
    private JwtService jwtService;

    @PostMapping("/auth/signup")
    public ResponseEntity<User> postMethodName(@RequestBody User user){
        User user1 = userService.signup(user);

        return ResponseEntity.ok(user1);
    }

    @PostMapping("/auth/login")
    public ResponseEntity<LoginResponse> loginUser(@RequestBody LoginDto loginDto){
        User user = userService.loginUser(loginDto);

        String jwtToken = jwtService.generateToken(new HashMap<>(), user);

        LoginResponse loginResponse = new LoginResponse();

        loginResponse.setToken(jwtToken);
        loginResponse.setTokenExpireTime(jwtService.getExpirationTime());

        return ResponseEntity.ok(loginResponse);
    }

    @GetMapping("/getUser")
    public  ResponseEntity<List<User>> getAllUser(){
       List<User> users = userService.getAllUsers();

       return  ResponseEntity.ok(users);
    }

}

























