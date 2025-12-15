package com.examly.springapp.model;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;

@Entity
public class Profile {
    @Id
    private int profileId;

    private String address;
    private String dob;
    private String gender;

    public Profile(){

    }

}
