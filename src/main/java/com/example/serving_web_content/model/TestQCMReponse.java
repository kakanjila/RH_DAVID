package com.example.serving_web_content.model;


import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.IdClass;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;


@Entity
@Table(name = "test_qcm_reponse")
@IdClass(TestQCMReponseId.class)
public class TestQCMReponse {
    @Id
    @ManyToOne
    @JoinColumn(name = "id_test")
    private TestQCM test;

    @Id
    @ManyToOne
    @JoinColumn(name = "id_qcm")
    private QCM qcm;

    @Column(name = "reponse_candidate")
    private String reponseCandidate;

    private Boolean correct;

    // Getters et Setters
    public TestQCM getTest() { return test; }
    public void setTest(TestQCM test) { this.test = test; }

    public QCM getQcm() { return qcm; }
    public void setQcm(QCM qcm) { this.qcm = qcm; }

    public String getReponseCandidate() { return reponseCandidate; }
    public void setReponseCandidate(String reponseCandidate) { this.reponseCandidate = reponseCandidate; }

    public Boolean getCorrect() { return correct; }
    public void setCorrect(Boolean correct) { this.correct = correct; }
}