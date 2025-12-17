package com.examly.springapp.controller;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.examly.springapp.model.AccountStatusLog;
import com.examly.springapp.service.AccountStatusLogService;

@RestController
@RequestMapping("/api")
public class AccountStatusLogController {
    @Autowired
    private AccountStatusLogService accountStatusLogService;

    @PostMapping("/logs")
    public ResponseEntity<AccountStatusLog> create(@RequestBody AccountStatusLog aobj){
        try{
            AccountStatusLog savedAccountStatusLog=accountStatusLogService.create(aobj);
            return new ResponseEntity<>(savedAccountStatusLog,HttpStatus.CREATED);
        }catch(Exception e){
            return new ResponseEntity<>(HttpStatus.INTERNAL_SERVER_ERROR);
        }
    }

    @GetMapping("/logs")
    public ResponseEntity<List<AccountStatusLog>> getAll(){
        List<AccountStatusLog> list=accountStatusLogService.read();
        if(list.isEmpty()){
            return new ResponseEntity<>(HttpStatus.NOT_FOUND);
        }
        else{
            return new ResponseEntity<>(list,HttpStatus.OK);
        }
    }

    @GetMapping("/logs/{id}")
    public ResponseEntity<AccountStatusLog> getData(@PathVariable int id){
        Optional<AccountStatusLog> obj=accountStatusLogService.getById(id);
        if (obj.isPresent()) {
            return new ResponseEntity<>(obj.get(),HttpStatus.OK);
        }
        else{
            return new ResponseEntity<>(HttpStatus.NOT_FOUND);
        }
    }
    //PUT and DELETE to do
}
