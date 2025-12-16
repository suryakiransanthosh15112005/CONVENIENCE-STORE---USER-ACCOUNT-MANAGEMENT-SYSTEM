package com.examly.springapp.model;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;

@Entity
public class AccountStatusLog {
    @Id
    private int loginId;

    private String status;

    

    public AccountStatusLog(int loginId, String status) {
        this.loginId = loginId;
        this.status = status;
    }



    public int getLoginId() {
        return loginId;
    }



    public void setLoginId(int loginId) {
        this.loginId = loginId;
    }



    public String getStatus() {
        return status;
    }



    public void setStatus(String status) {
        this.status = status;
    }



    public AccountStatusLog(){

    }
}
