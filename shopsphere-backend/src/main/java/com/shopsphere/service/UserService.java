package com.shopsphere.service;

import com.shopsphere.entity.User;
import com.shopsphere.repository.UserRepository;//connect to userrepository  so can talk to user repo
import com.shopsphere.dto.RegisterRequest;
import org.springframework.stereotype.Service;//library allow you to use the annotation like @service

@Service//after annotation spring mark this class as  service class contain business logic


public class UserService {
    private final UserRepository userRepository;//userrepo is type like datatype and next userRepo is variable

    public UserService(UserRepository userRepository) {//constructor dependency injection(same name as class
        this.userRepository = userRepository;// public other class can access and userService is construtor name
        //constructor parameter .it recevies repository object
    }

    public void registrerUser(RegisterRequest request) {//other classes can access and void return nothing checkEmail is
        //method name and string email input it receives
        if (userRepository.existsByEmail(request.getEmail())) {//this call the repository method ,if email exist ,return true
            throw new RuntimeException("Email already exists");//exception handling if email alredy exist

        }
        User user = new User();

        user.setName(request.getName());
        user.setEmail(request.getEmail());
        user.setPassword(request.getPassword());



    }
}
