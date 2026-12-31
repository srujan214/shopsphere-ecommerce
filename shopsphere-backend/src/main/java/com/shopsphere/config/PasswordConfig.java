package com.shopsphere.config;//this class belong to config package //this class is for hasjimg the password

import org.springframework.context.annotation.Bean;//import the Bean annotation
import org.springframework.context.annotation.Configuration;//import the configaration annotation
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;//import the BCrypt implememtation class
import org.springframework.security.crypto.password.PasswordEncoder;//

@Configuration//this tells spring that this class contains configarations definations
public class PasswordConfig {
    @Bean//
    public PasswordEncoder passwordEncoder(){
        return new BCryptPasswordEncoder();// new create objects BCryptpasswordEncoder call the constructor fron service layer
        //spring returns object as bean
    }
}
