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

import com.examly.springapp.model.UserRoleMapping;
import com.examly.springapp.service.UserRoleMappingService;

@RestController
@RequestMapping("/api")
public class UserRoleMappingController {
    @Autowired
    private UserRoleMappingService userRoleMappingService;

    @PostMapping("/userRoleMappings")
    public ResponseEntity<UserRoleMapping> create(@RequestBody UserRoleMapping urobj){
        try{
            UserRoleMapping savedUserRoleMapping=userRoleMappingService.create(urobj);
            return new ResponseEntity<>(savedUserRoleMapping,HttpStatus.CREATED);
        }
        catch(Exception e){
            return new ResponseEntity<>(HttpStatus.INTERNAL_SERVER_ERROR);
        }
    }

    @GetMapping("/userRoleMappings")
    public ResponseEntity<List<UserRoleMapping>> getAll(){
        List<UserRoleMapping> list=userRoleMappingService.read();
        if(list.isEmpty()){
            return new ResponseEntity<>(HttpStatus.NOT_FOUND);
        }else{
            return new ResponseEntity<>(HttpStatus.OK);
    }
}

    @GetMapping("/userRoleMappings/{id}")
    public ResponseEntity<UserRoleMapping> getData(@PathVariable Long id){
        Optional<UserRoleMapping> obj=userRoleMappingService.getById(id);
        if (obj.isPresent()) {
            return new ResponseEntity<>(obj.get(),HttpStatus.OK);
        }
        else{
            return new ResponseEntity<>(HttpStatus.NOT_FOUND);
        }
    }
    @PutMapping("/userRoleMappings/{id}")
    public ResponseEntity<UserRoleMapping> update(@PathVariable Long id,@RequestBody UserRoleMapping urobj){
        try{
            UserRoleMapping updatedUserRoleMapping=userRoleMappingService.update(id,urobj);
            return new ResponseEntity<>(updatedUserRoleMapping,HttpStatus.OK);
        }catch(Exception e){
            return new ResponseEntity<>(HttpStatus.NOT_FOUND);
        }
    }

    @DeleteMapping("/userRoleMappings/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id){
        userRoleMappingService.delete(id);
        return new ResponseEntity<>(HttpStatus.NO_CONTENT);
    }
    @GetMapping("/userRoleMappings/user/{userId}")
    public ResponseEntity<List<UserRoleMapping>> getByUserId(@PathVariable Long userId) {

    List<UserRoleMapping> list = userRoleMappingService.getByUserId(userId);

    if (list.isEmpty()) {
        return new ResponseEntity<>(HttpStatus.NO_CONTENT);
    }
    return new ResponseEntity<>(list, HttpStatus.OK);
    }
    @GetMapping("/userRoleMappings/user/{userId}/role/{roleId}")
    public ResponseEntity<UserRoleMapping> getByUserIdAndRoleId(@PathVariable Long userId,@PathVariable Long roleId) {
    Optional<UserRoleMapping> obj =userRoleMappingService.getByUserIdAndRoleId(userId, roleId);
    if (obj.isPresent()) {
        return new ResponseEntity<>(obj.get(), HttpStatus.OK);
    }
    else{
        return new ResponseEntity<>(HttpStatus.NOT_FOUND);
    }
    }

}
