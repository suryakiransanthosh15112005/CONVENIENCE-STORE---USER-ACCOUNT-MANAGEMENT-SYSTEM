package com.examly.springapp.service;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.examly.springapp.model.Role;
import com.examly.springapp.model.UserAccount;
import com.examly.springapp.repository.RoleRepo;
import com.examly.springapp.repository.UserAccountRepo;

@Service
public class UserAccountService {
    @Autowired
    private UserAccountRepo userAccountRepo;

    public UserAccount create(UserAccount uobj){
        return userAccountRepo.save(uobj);
    }

    public List<UserAccount> read(){
        return userAccountRepo.findAll();
    }

    public Optional<UserAccount>getById(Integer id){
        Optional<UserAccount> obj=userAccountRepo.findById(id);
        return obj;
    }


}