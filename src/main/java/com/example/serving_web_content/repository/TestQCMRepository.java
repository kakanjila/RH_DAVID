package com.example.serving_web_content.repository;

import java.util.Optional;

import com.example.serving_web_content.model.TestQCM;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;


@Repository
public interface TestQCMRepository extends JpaRepository<TestQCM, Long> {
    Optional<TestQCM> findTopByCandidatureIdOrderByDateTestDesc(Long candidatureId);
    
    @Query("SELECT AVG(t.score) FROM TestQCM t WHERE t.candidature.annonce.id = :annonceId")
    Double findAverageScoreByAnnonceId(@Param("annonceId") Long annonceId);
    
    @Query("SELECT t FROM TestQCM t WHERE t.candidature.id = :candidatureId")
    Optional<TestQCM> findFirstByCandidatureId(@Param("candidatureId") Long candidatureId);

 @Query(value = "SELECT * FROM test_qcm WHERE id_candidature = :candidatureId", nativeQuery = true)
    List<TestQCM> findByCandidatureId(@Param("candidatureId") Long candidatureId);
 
}