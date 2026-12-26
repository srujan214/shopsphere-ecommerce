package com.shopsphere.entity;

import jakarta.persistence.*;/*all these annotation belong to jakarta.persistence library
* :- represent we can use any types available in  jakarta without importing individually   */

@Entity//tells JPA this class represent a database
@Table(name = "users")

public class User {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)//generate the id automatically
    private long id ;// directly acceessible  only inside the user class (encapsulation : limiting the access "
    private String name;//string is datatype use to store the words
    private String email;
    private String password;

    //no argument consrtuctor
     public User(){

     }
    //Getters
    public Long getId(){
         return id ;
    }
    public String getName(){
         return name ;
    }
    public String getEmail(){
         return email;
    }
    public String getPassword(){
         return password;
    }
    //setters
    public void setName(String name){
         this .name =name ;
    }
    public void setEmail(String email){
         this .email=email;
    }
    public void setPassword(String password){
         this .password=password ;
    }

}
