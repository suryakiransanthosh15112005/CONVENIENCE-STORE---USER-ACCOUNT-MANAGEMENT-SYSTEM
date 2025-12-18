package com.examly.springapp.service;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.examly.springapp.model.UserRoleMapping;
import com.examly.springapp.repository.UserRoleMappingRepo;
@Service
public class UserRoleMappingService {
    @Autowired
    private UserRoleMappingRepo userRoleMappingRepo;

    public UserRoleMapping create(UserRoleMapping urobj){
        return userRoleMappingRepo.save(urobj);
    }

    public List<UserRoleMapping> read(){
        return userRoleMappingRepo.findAll();
    }

    public Optional<UserRoleMapping>getById(Integer id){
        Optional<UserRoleMapping> obj=userRoleMappingRepo.findById(id);
        return obj;
    }
    
}
