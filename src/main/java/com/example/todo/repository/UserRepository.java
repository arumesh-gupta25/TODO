package com.example.todo.repository;

import com.example.todo.models.authModel;
import org.springframework.data.mongodb.repository.MongoRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface UserRepository extends MongoRepository<authModel, String> {
    Optional<authModel> findByEmail(String email);
}
