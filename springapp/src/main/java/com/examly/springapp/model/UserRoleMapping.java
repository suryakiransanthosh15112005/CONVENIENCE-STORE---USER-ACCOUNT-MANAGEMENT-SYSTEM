package com.examly.springapp.model;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;

@Entity
public class UserRoleMapping {
    @Id
    private int mapId;
    
    public UserRoleMapping(int mapId) {
        this.mapId = mapId;
    }

    public UserRoleMapping(){
        
    }

    public int getMapId() {
        return mapId;
    }

    public void setMapId(int mapId) {
        this.mapId = mapId;
    }
}
