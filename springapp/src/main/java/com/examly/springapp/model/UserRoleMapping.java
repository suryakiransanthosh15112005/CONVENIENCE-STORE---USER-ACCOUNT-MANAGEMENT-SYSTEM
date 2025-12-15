package com.examly.springapp.model;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;

@Entity
public class UserRoleMapping {
    @Id
    private int mapId;

    public UserRoleMapping(){
        
    }
}
