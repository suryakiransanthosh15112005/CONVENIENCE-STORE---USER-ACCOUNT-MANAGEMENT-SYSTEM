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

import com.examly.springapp.model.Profile;
import com.examly.springapp.model.UserAccount;
import com.examly.springapp.service.UserAccountService;

@RestController
@RequestMapping("/api")
public class UserAccountController {
    @Autowired
    private UserAccountService userAccountService;

    @PostMapping("/users")
    public ResponseEntity<UserAccount> create(@RequestBody UserAccount uobj){
        try{
            UserAccount savedUserAccount=userAccountService.create(uobj);
            return new ResponseEntity<>(savedUserAccount,HttpStatus.OK);
        }
        catch(Exception e){
            return new ResponseEntity<>(HttpStatus.INTERNAL_SERVER_ERROR);
        }
    }

    @GetMapping("/users")
    public ResponseEntity<List<UserAccount>> getAll(){
        List<UserAccount> list=userAccountService.read();
        if(list.isEmpty()){
            return new ResponseEntity<>(HttpStatus.NOT_FOUND);
        }else{
            return new ResponseEntity<>(HttpStatus.OK);
    }
}

    @GetMapping("/users/{id}")
    public ResponseEntity<UserAccount> getData(@PathVariable Long id){
        Optional<UserAccount> obj=userAccountService.getById(id);
        if (obj.isPresent()) {
            return new ResponseEntity<>(obj.get(),HttpStatus.OK);
        }
        else{
            return new ResponseEntity<>(HttpStatus.NOT_FOUND);
        }
    }
    @PutMapping("/users/{id}")
    public ResponseEntity<UserAccount> update(@PathVariable Long id,@RequestBody UserAccount uobj){
        try{
            UserAccount updatedUserAccount=userAccountService.update(id,uobj);
            return new ResponseEntity<>(updatedUserAccount,HttpStatus.OK);
        }catch(Exception e){
            return new ResponseEntity<>(HttpStatus.NOT_FOUND);
        }
    }

    @DeleteMapping("/users/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id){
        userAccountService.delete(id);
        return new ResponseEntity<>(HttpStatus.NO_CONTENT);
    }

}
