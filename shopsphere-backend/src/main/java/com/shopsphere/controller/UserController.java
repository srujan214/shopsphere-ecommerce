package com.shopsphere.controller;//this class belong to this package

import com.shopsphere.dto.RegisterRequest;
import com.shopsphere.service.UserService;
import org.springframework.web.bind.annotation.*;//this import allow you yse  all annotation
import com.shopsphere.dto.LoginRequest;
import org.springframework.web.bind.annotation.GetMapping;

@RestController//tells spring its controller class handle restAPIs
@RequestMapping("/api/users")//define common URL path for all endpoints inside the controller

public class UserController {//userController name of our class
    private final UserService userService ;//userService datatype of the vriable userService

 //constructor
    public UserController(UserService userService){//spring sees that the constructor requires UserService object
        this.userService = userService ;
    }
    @PostMapping("/register")//when someone send an HTTP request to /register under this controller base URL
    //http://localhost:8080/api/users/register
 //registration method
    public String registerUser(@RequestBody RegisterRequest request){/*regiterUser is method name (@RequestBody : -
                                                               tells spring to read the http request body*/
        userService.registerUser(request);//this is where controller connects to the service layer
        return "user registerd successfully";/*this send a text response to the client after the service call complete
                                                  successfully*/
    }
//
    @PostMapping("/login")//receive http request at /login
    public String loginuser(@RequestBody LoginRequest request){

      return userService.loginUser(request);
        //endpoin is POST http://localhost:8080/api/users/login
    }
    @GetMapping("/profile")
    public String profile(){
        return "you are authenticated!";
    }
}

