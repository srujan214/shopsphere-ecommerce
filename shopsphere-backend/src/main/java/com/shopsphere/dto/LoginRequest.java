package com.shopsphere.dto;//this clss belong to dto package
//for registration we had name,email,password
//but for login we need only 2 email and password
//its like blueprint jackson populate the space called java object than route to mvc controller ,this call service mthods

public class LoginRequest {//class name LoginRequest
    private String email;
    private String password;

    public String getEmail() {
        return email;
    }
    public void setEmail(String email) {
        this.email=email;
    }
    public String getPassword(){
        return password;
    }
    public void setPassword(String password){
        this.password=password;
    }
}
