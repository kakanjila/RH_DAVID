package com.example.serving_web_content.repository;


import com.example.serving_web_content.model.*;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;


@Repository
public interface TestQCMReponseRepository extends JpaRepository<TestQCMReponse, TestQCMReponseId> {
    List<TestQCMReponse> findByTestId(Long testId);
    List<TestQCMReponse> findByQcmId(Long qcmId);
    
    @Query("SELECT COUNT(r) FROM TestQCMReponse r WHERE r.test.id = :testId AND r.correct = true")
    Integer countCorrectAnswersByTestId(@Param("testId") Long testId);
}