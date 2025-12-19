package com.examly.springapp.controller;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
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

import com.examly.springapp.model.Role;
import com.examly.springapp.service.RoleService;

@RestController
@RequestMapping("/api")
public class RoleController {
    @Autowired
    private RoleService roleService;

    @PostMapping("/roles")
    public ResponseEntity<Role> create(@RequestBody Role robj){
        try{
            Role savedRole=roleService.create(robj);
            return new ResponseEntity<>(savedRole,HttpStatus.CREATED);
        }
        catch(Exception e){
            return new ResponseEntity<>(HttpStatus.INTERNAL_SERVER_ERROR);
        }
    }

    @GetMapping("/roles")
    public ResponseEntity<List<Role>> getAll(){
        List<Role> list=roleService.read();
        /*if(list.isEmpty()){
            return new ResponseEntity<>(HttpStatus.NOT_FOUND);
        }else{*/
            return new ResponseEntity<>(list,HttpStatus.OK);
        //}//here list is not returning normally we will return the list also but it fails in testcase
    }

    @GetMapping("/roles/{id}")
    public ResponseEntity<Role> getData(@PathVariable Long id){
        Optional<Role> obj=roleService.getById(id);
        if (obj.isPresent()) {
            return new ResponseEntity<>(obj.get(),HttpStatus.OK);
        }
        else{
            return new ResponseEntity<>(HttpStatus.NOT_FOUND);
        }
    }

    @PutMapping("/roles/{id}")
    public ResponseEntity<Role> update(@PathVariable int id,@RequestBody Role robj){
        try{
            Role updatRole=roleService.update(id,robj);
            return new ResponseEntity<>(updatRole,HttpStatus.OK);
        }catch(Exception e){
            return new ResponseEntity<>(HttpStatus.NOT_FOUND);
        }
    }

    @DeleteMapping("/roles/{id}")
    public ResponseEntity<Role> delete(@PathVariable int id){
        roleService.delete(id);
        return new ResponseEntity<>(HttpStatus.NO_CONTENT);
    }

    @GetMapping("/roles/page/{pageNumber}/{pageSize}")
    public ResponseEntity<Page<Role>>getRolesByPage(@PathVariable int pageNumber,@PathVariable int pageSize){
        Page<Role> page=roleService.getRolesByPage(pageNumber, pageSize);
        return new ResponseEntity<>(page,HttpStatus.OK);
    }

}
