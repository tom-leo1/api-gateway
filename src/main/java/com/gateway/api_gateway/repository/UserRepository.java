package com.gateway.api_gateway.repository;

import com.gateway.api_gateway.model.User;
import org.springframework.stereotype.Repository;
import org.springframework.data.mongodb.repository.MongoRepository;

import java.util.List;

@Repository
public interface UserRepository extends MongoRepository<User,String>{
 
    User findByUsername(String username);
}
