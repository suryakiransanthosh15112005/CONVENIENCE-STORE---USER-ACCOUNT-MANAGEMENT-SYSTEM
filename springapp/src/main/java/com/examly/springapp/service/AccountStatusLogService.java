package com.examly.springapp.service;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.examly.springapp.model.AccountStatusLog;
import com.examly.springapp.repository.AccountStatusLogRepo;

@Service
public class AccountStatusLogService {
    @Autowired
    private AccountStatusLogRepo accountStatusLogRepo;

    public AccountStatusLog create(AccountStatusLog aobj){
        return accountStatusLogRepo.save(aobj);
    }

    public List<AccountStatusLog> read(){
        return accountStatusLogRepo.findAll();
    }

    public Optional<AccountStatusLog>getById(Long id){
        Optional <AccountStatusLog> obj=accountStatusLogRepo.findById(id);
        return obj;
    }
    //PUT and DELETE to do
    public AccountStatusLog update(Long id,AccountStatusLog aobj){
        aobj.setId(id);
        return accountStatusLogRepo.save(aobj);
    }
    public void delete(Long id){
        if (accountStatusLogRepo.existsById(id)) {
            accountStatusLogRepo.deleteById(id);
        }else{
            throw new RuntimeException("Log not found");
        }
    }



}
