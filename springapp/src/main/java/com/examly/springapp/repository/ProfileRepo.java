package com.examly.springapp.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import com.examly.springapp.model.Profile;

@Repository
public interface ProfileRepo extends JpaRepository<Profile,Long>{
    @Query("SELECT p FROM Profile p WHERE p.firstName = :firstName")
    public List<Profile> findByFirstName(String firstName);

    @Query("SELECT p FROM Profile p WHERE p.firstName=:firstName AND p.address=:address")
    public List<Profile> findByFirstNameAndAddress(String firstName,String address);
}
