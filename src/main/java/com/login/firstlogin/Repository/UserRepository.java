package com.login.firstlogin.Repository;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import com.login.firstlogin.Entity.Signup;

public interface UserRepository extends  JpaRepository<Signup, Long>{

    Optional<Signup> findByUserName(String userName);
    
    Optional<Signup> findByUserEmail(String userEmail);
}
