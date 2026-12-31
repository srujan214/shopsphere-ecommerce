package com.shopsphere.service;

import com.shopsphere.entity.User;
import com.shopsphere.repository.UserRepository;//connect to userrepository  so can talk to user repo
import com.shopsphere.dto.RegisterRequest;
import org.springframework.stereotype.Service;//library allow you to use the annotation like @service
import org.springframework.security.crypto.password.PasswordEncoder;
import com.shopsphere.dto.LoginRequest;//it will receive login method will receive login DTO
import com.shopsphere.service.JwtService;//
import java.util.Optional;

@Service//after annotation spring mark this class as  service class contain business logic


public class UserService {//initializing
    private final UserRepository userRepository;//userrepo is type like datatype and next userRepo is variable
    private final PasswordEncoder passwordEncoder;//added for  password hashing
    private final JwtService jwtService;

    //constructor (constructor do not have retun type) have( 2 +1 after jwt) parameters
    public UserService(UserRepository userRepository,PasswordEncoder passwordEncoder,JwtService jwtService) {//constructor dependency  injection
                                                                                        //(same name as class
        this.userRepository = userRepository;//this.userrepo is instace variable ,right is constructor parameter
        this.passwordEncoder = passwordEncoder;//hashes the password
        this.jwtService= jwtService;//constructor dependency injection
        //left side is instace variable and right is parameter received from spring
    }
//actual registration method
    public void registerUser(RegisterRequest request) {//other classes can access and void return nothing checkEmail is
        //method name and string email input it receives
 //check whether email exist //this exitByEmail declared in our user repository boolean //only implimantaion no return
        if (userRepository.existsByEmail(request.getEmail())) {//this call the repository method ,if email exist ,return true
            throw new RuntimeException("Email already exists");//exception handling if email alredy exist

        }
     //create a new user object
        User user = new User();//User is entity class imported from entity package
        //transfer data from dto to entity
        user.setName(request.getName());//retrive name from the dto
        user.setEmail(request.getEmail());//store that name in entity object

        //hash the password
        //hashedpassword is variable to store the the hash
        String hashedPassword =passwordEncoder.encode(request.getPassword());//retrieve original pass from dto//method encode
        user.setPassword(hashedPassword);//this store the hash in user entity,not the original password
        //save user into my sql
        userRepository.save(user);//userRepository is the repository object and save() jpa method and user is entity object we want to persist



    }
    //login logic
    public String loginUser(LoginRequest request) {
        /*step1:
        * get the email from the login request
        * search for registered user in mysql
        * if user doesn't exist thow an exception  */

        User user =userRepository.findByEmail(request.getEmail()).orElseThrow(() ->
         new RuntimeException("user not found "));
        /* step 2 :
        * first argument :password enterd during login
        * second argument: BCrypt hash retrieved from MySql
        * matches() check wheather they corresponds */

        boolean passwordsValid = passwordEncoder.matches(request.getPassword(), user.getPassword());
        /* step3 :
        * if pass is incorrect ,reject login*/
        if (!passwordsValid) {
            throw new RuntimeException("Invalid password");

        }
        //step 4
        //generate JWT token
        return jwtService.generateToken(user.getEmail());//if klogin successful jwt generate the token and return to user
    }
}
