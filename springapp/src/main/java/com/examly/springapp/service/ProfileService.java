package com.examly.springapp.service;

import java.util.List;
import java.util.Optional;
import java.util.jar.Attributes.Name;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.examly.springapp.model.AccountStatusLog;
import com.examly.springapp.model.Profile;
import com.examly.springapp.model.UserRoleMapping;
import com.examly.springapp.repository.ProfileRepo;

@Service
public class ProfileService {
    @Autowired
    private ProfileRepo profileRepo;

    public Profile create(Profile pobj){
        return profileRepo.save(pobj);
    }

    public List<Profile> read(){
        return profileRepo.findAll();
    }

    public Optional<Profile>getById(Long id){
        Optional<Profile> obj=profileRepo.findById(id);
        return obj;
    }

    public Profile update(Long id,Profile pobj){
        pobj.setId(id);
        return profileRepo.save(pobj);
    }
    public void delete(Long id){
        if (profileRepo.existsById(id)) {
            profileRepo.deleteById(id);
        }else{
            throw new RuntimeException("Log not found");
        }
    }
    public List<Profile> getByFirstName(String firstName) {
    return profileRepo.findByFirstName(firstName);
    }
    public List<Profile> getByFirstNameAndAddress(String firstName,String address) {
        return profileRepo.findByFirstNameAndAddress(firstName,address);
    }

}
