package com.example.UserResistration.repo;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.example.UserResistration.model.Users;

@Repository
public interface UserRepo extends JpaRepository<Users,Long> {
    
}

