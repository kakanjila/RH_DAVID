package com.example.serving_web_content.repository;

import com.example.serving_web_content.model.*;
import org.springframework.data.jpa.repository.JpaRepository;

import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;
import java.util.List;

@Repository
public interface QCMRepository extends JpaRepository<QCM, Long> {

    @Query("SELECT q FROM QCM q WHERE q.branche.id = :brancheId ")
    List<QCM> findRandomByBrancheId(@Param("brancheId") Long brancheId);

    List<QCM> findByBrancheId(Long brancheId);

    List<QCM> findByBrancheNom(String brancheNom);

}
