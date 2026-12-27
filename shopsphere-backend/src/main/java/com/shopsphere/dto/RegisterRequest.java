package com.shopsphere.dto;//this classbelong to this package //package is java keyword

public class RegisterRequest {//class declaration//class act as blueprint to create objects
    private String name;//private : limiting the the direct access and string is data type use to store text
    private String email;//  ; :- end of java statement
    private String password;

    public String getName() {//get use to access the private variable data
        return name;//return send the value back
    }
    public void setname (String name){//this method doesnt return value
        this.name=name ;//the instance variable belonging to the current object
    }
    public String getEmail() {
        return email;
    }
    public void setEmail(String email){
        this.email=email;
    }
    public String getPassword(){
        return password ;
    }
    public void setPassword(String password ){
        this.password=password;
    }


}
