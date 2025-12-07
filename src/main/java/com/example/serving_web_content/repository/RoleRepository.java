package com.example.serving_web_content.repository;

import com.example.serving_web_content.model.*;
import org.springframework.data.jpa.repository.JpaRepository;

import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;
import java.util.List;

@Repository
public interface RoleRepository extends JpaRepository<Role, Long> {

    @Query(value="SELECT * FROM role  WHERE nom = 'employer' ",nativeQuery = true)
    List<Role> findRole();

    @Query(value="SELECT * FROM role  WHERE nom = 'Candidat' ",nativeQuery = true)
    List<Role> findRoleCandidat();


}
