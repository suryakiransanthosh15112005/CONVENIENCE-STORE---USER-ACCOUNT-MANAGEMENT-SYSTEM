package com.examly.springapp.service;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.examly.springapp.model.UserAccount;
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

    public Optional<UserRoleMapping>getById(Long id){
        Optional<UserRoleMapping> obj=userRoleMappingRepo.findById(id);
        return obj;
    }
    public UserRoleMapping update(Long id,UserRoleMapping urobj){
        urobj.setId(id);
        return userRoleMappingRepo.save(urobj);
    }
    public void delete(Long id){
        if (userRoleMappingRepo.existsById(id)) {
            userRoleMappingRepo.deleteById(id);
        }else{
            throw new RuntimeException("Log not found");
        }
    }
    public List<UserRoleMapping> getByUserId(Long userId) {
    return userRoleMappingRepo.findByUserId(userId);
    }
    public Optional<UserRoleMapping> getByUserIdAndRoleId(Long userId,Long roleId){
        return userRoleMappingRepo.findByUserIdAndRoleId(userId, roleId);
    }
    
}
