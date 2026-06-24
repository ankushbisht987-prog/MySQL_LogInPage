package com.login.firstlogin.Services;

import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Service;

import com.login.firstlogin.Entity.Login;
import com.login.firstlogin.Entity.Signup;
import com.login.firstlogin.Repository.UserRepository;

@Service
public class UserServices {
    private final  UserRepository userRepo;

    public UserServices(UserRepository userRepo){
        this.userRepo = userRepo;
    }
    private final BCryptPasswordEncoder encoder = new BCryptPasswordEncoder(12);

    public String registerUser(Signup request){
        String password = request.getPassword();
        if(password.length() < 8){
            return "Password at least 8 character";
        }
        if(!password.matches(".*[A-Z].*"))
            return "Password Must contain Upper Letter";
        if (!password.matches(".*[a-z].*"))
            return "Password Must Contain Lower Letter";
        if(!password.matches(".*\\d.*"))
            return "Password must contain one digit";
        if(!password.matches(".*[@#$%^&+=!].*"))
            return "Password must contain one special character";


        if(userRepo.findByUserEmail(request.getUserEmail()).isPresent()){
            return "User Already Exist";
        }

        if(userRepo.findByUserName(request.getUserName()).isPresent()){
            return "User Already Exist";
        }

        Signup user = new Signup();
        user.setUserEmail(request.getUserEmail());
        user.setUserName(request.getUserName());
        user.setPassword(encoder.encode(request.getPassword()));


        userRepo.save(user);
        return "Signup Successfully";
    }

    public String loginUser(Login request){
        Signup user = userRepo.findByUserName(request.getUserName())
                                .orElse(null);
        if(user == null){
            return "User NOt Found";
        }
        // System.out.println("Entered Password = " + request.getPassword());
        // System.out.println("DB Password = " + user.getPassword());
        if(encoder.matches(request.getPassword(), user.getPassword())){
            return "Login Successfully";
        }
        return "Invalid Password";
    }
}
