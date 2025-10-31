package com.example.demo.entities;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity
@Table(name = "users")
public class User {
    @Id
    private Long id;


    private String firstName;
    private String lastName;
    private String username;
    private String password;
    private boolean isActive;

    private boolean confirmed;
    private String confirmation;

    public User() {}

    public String getFirstName(){
        return firstName;
    }

    public void setFirstName(String firstName){
        this.firstName = firstName;
    }

    public String getLastName(){
        return lastName;
    }

    public void setLastName(String lastName){
        this.lastName = lastName;
    }

    public void setUsername(String username){
        this.username = username;
    }

    public String getUsername(){
        return username;
    }

    public void setPassword(String password) { this.password = password; }

    public String getPassword(){
        return password;
    }

    public void setActive(boolean isActive){
        this.isActive = isActive;
    }
    public boolean isActive(){
        return isActive;
    }


    public void setConfirmation(String confirmation){
        this.confirmation = confirmation;
    }
    public String getConfirmation(){
        return confirmation;
    }

    public void setConfirmed(){
        this.confirmed = true;
    }

    public boolean isConfirmed(){
        return confirmed;
    }

}
