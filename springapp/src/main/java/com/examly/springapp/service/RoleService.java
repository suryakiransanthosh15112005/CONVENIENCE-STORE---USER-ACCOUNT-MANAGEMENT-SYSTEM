package com.examly.springapp.service;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;

import com.examly.springapp.model.Role;
import com.examly.springapp.repository.RoleRepo;

@Service
public class RoleService {
    @Autowired
    private RoleRepo roleRepo;

    public Role create(Role robj){
        return roleRepo.save(robj);
    }

    public List<Role> read(){
        return roleRepo.findAll();
    }

    public Optional<Role>getById(Long id){
        Optional<Role> obj=roleRepo.findById(id);
        return obj;
    }

    public Role update(Integer id,Role robj){
        robj.setId(Long.valueOf(id));
        return roleRepo.save(robj);
    }
    
    public void delete(Integer id){
        roleRepo.deleteById(Long.valueOf(id));
    }

    public Page<Role> getRolesByPage(int pageNumber,int pageSize){
        Pageable pageable=PageRequest.of(pageNumber, pageSize, Sort.by("id").ascending());
        return roleRepo.findAll(pageable);
    }

}