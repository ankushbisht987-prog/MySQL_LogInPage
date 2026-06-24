package com.login.firstlogin.Controller;

import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.login.firstlogin.Entity.Login;
import com.login.firstlogin.Entity.Signup;
import com.login.firstlogin.Services.UserServices;

import jakarta.validation.Valid;

@RestController
@RequestMapping("/auth")
public class AuthController  {
    
    private final UserServices userServices;

    public AuthController(UserServices userServices){
        this.userServices =userServices;
    }

    @PostMapping("/register")
    public String register(@Valid @RequestBody Signup request){
        System.out.println("You enter Successfully");
        return userServices.registerUser(request);
    }

    @PostMapping("/login")
    public String login(@RequestBody Login login) {
        return userServices.loginUser(login);
    }
    

}
