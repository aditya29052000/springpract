package com.example.UserResistration.controller;


import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.UserResistration.model.Users;
import com.example.UserResistration.service.UserService;

@RestController
@RequestMapping("/users")
public class Usercontroller {
    
    @Autowired
    public UserService userService;

    @PostMapping
    public Users postdata(@RequestBody Users users){
        return userService.savedata(users);
    }

    @GetMapping
    public List<Users> getdata(){
        return userService.readdata();
    }

    @DeleteMapping("/{id}")
    public void detdata(@PathVariable Long id){
        userService.deleteuser(id);
    }
}
