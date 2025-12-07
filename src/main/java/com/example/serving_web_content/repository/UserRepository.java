package com.example.serving_web_content.repository;

import com.example.serving_web_content.model.User;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;
import java.util.List;

@Repository
public interface UserRepository extends JpaRepository<User, Long> {
    // User findByUsername(String username);

    
    @Query(value ="SELECT * FROM user  WHERE login = :login", nativeQuery = true)
    List<User> findByLogin(@Param("login") String login);


}