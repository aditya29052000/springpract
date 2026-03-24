package com.example.UserResistration.service;


import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.UserResistration.model.Users;
import com.example.UserResistration.repo.UserRepo;

@Service
public class UserService {
    
    @Autowired
    public UserRepo userRepo;

   
    
    public Users savedata(Users users){
        return userRepo.save(users);
    }

    public List<Users> readdata(){
        return userRepo.findAll();
    }
    
    public void deleteuser(long id){
        userRepo.deleteById(id);
    }

}