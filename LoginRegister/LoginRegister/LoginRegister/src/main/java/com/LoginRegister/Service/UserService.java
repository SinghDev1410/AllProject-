package com.LoginRegister.Service;

import com.LoginRegister.Model.User;
import com.LoginRegister.Repo.UserRepo;
import com.LoginRegister.Request.LoginRequest;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Service
public class UserService {

    @Autowired
    UserRepo userRepo;

    public User addUser(User user){
        return userRepo.save(user);
    }

    public boolean loginUser(LoginRequest loginRequest){
        Optional<User> user = userRepo.findById(loginRequest.getUserId());

        if (!user.isPresent()) return false;  // Correctly check if user is present

        User user1 = user.get();
        if (!user1.getPassword().equals(loginRequest.getPassword())) return false;

        return true;
    }

//    public boolean loginUser(LoginRequest loginRequest){
//        Optional<User> user = userRepo.findById(loginRequest.getUserId());
//        if(user == null) return false;
//        User user1 = user.get();
//        if(!user1.getPassword().equals(loginRequest.getPassword())) return false;
//        return true;
//
//    }
}
