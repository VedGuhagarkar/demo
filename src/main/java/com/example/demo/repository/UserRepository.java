package com.example.demo.repository;

import java.util.Optional;

import org.springframework.data.mongodb.repository.MongoRepository;

import com.example.demo.model.AppUser;

public interface UserRepository extends MongoRepository<AppUser, String> 
{

    Optional<AppUser> findFirstByUsername(String username);
}
