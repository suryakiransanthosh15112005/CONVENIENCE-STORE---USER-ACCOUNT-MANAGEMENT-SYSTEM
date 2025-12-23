package com.examly.springapp.controller;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.examly.springapp.model.AccountStatusLog;
import com.examly.springapp.model.Profile;
import com.examly.springapp.model.UserRoleMapping;
import com.examly.springapp.service.ProfileService;

@RestController
@RequestMapping("/api")
public class ProfileController {
    @Autowired
    private ProfileService profileService;

    @PostMapping("/profiles")
    public ResponseEntity<Profile> create(@RequestBody Profile pobj){
        try{
            Profile savedProfile=profileService.create(pobj);
            return new ResponseEntity<>(savedProfile,HttpStatus.CREATED);
        }
        catch(Exception e){
            return new ResponseEntity<>(HttpStatus.INTERNAL_SERVER_ERROR);
        }
    }

    @GetMapping("/profiles")
    public ResponseEntity<List<Profile>> getAll(){
        List<Profile> list=profileService.read();
        if(list.isEmpty()){
            return new ResponseEntity<>(HttpStatus.NOT_FOUND);
        }else{
            return new ResponseEntity<>(list,HttpStatus.OK);
        }
    }

    @GetMapping("/profiles/{id}")
    public ResponseEntity<Profile> getData(@PathVariable Long id){
        Optional<Profile> obj=profileService.getById(id);
        if (obj.isPresent()) {
            return new ResponseEntity<>(obj.get(),HttpStatus.OK);
        }
        else{
            return new ResponseEntity<>(HttpStatus.NOT_FOUND);
        }
    }

    @PutMapping("/profiles/{id}")
    public ResponseEntity<Profile> update(@PathVariable Long id,@RequestBody Profile pobj){
        try{
            Profile updatedProfile=profileService.update(id,pobj);
            return new ResponseEntity<>(updatedProfile,HttpStatus.OK);
        }catch(Exception e){
            return new ResponseEntity<>(HttpStatus.NOT_FOUND);
        }
    }

    @DeleteMapping("/profiles/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id){
        profileService.delete(id);
        return new ResponseEntity<>(HttpStatus.NO_CONTENT);
    }
    @GetMapping("/profiles/name/{firstName}")
    public ResponseEntity<List<Profile>> getByProfileName(@PathVariable String firstName) {

    List<Profile> list = profileService.getByFirstName(firstName);

    if (list.isEmpty()) {
        return new ResponseEntity<>(HttpStatus.NO_CONTENT);
    }
    return new ResponseEntity<>(list, HttpStatus.OK);
    }
    @GetMapping("/profiles/search/{firstName}/{address}")
    public ResponseEntity<List<Profile>> getProfilesByNameAndAddress(@PathVariable String firstName,@PathVariable String address) {
    List<Profile> list =profileService.getByFirstNameAndAddress(firstName, address);
    if (list.isEmpty()) {
        return new ResponseEntity<>(HttpStatus.NO_CONTENT);
    }
    else{
        return new ResponseEntity<>(list,HttpStatus.OK);
    }

}
}
