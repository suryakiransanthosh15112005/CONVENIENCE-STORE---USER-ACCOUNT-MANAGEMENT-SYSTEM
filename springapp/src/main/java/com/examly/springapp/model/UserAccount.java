package com.examly.springapp.model;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;

@Entity
public class UserAccount {
    
    @Id
    private int customerId;

    private String firstName;
    private String lastName;
    private String email;
    private String phone;
    private String status;

    public UserAccount(){
        
    }
}
