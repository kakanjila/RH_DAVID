package com.example.serving_web_content.model;

import java.io.Serializable;



public class TestQCMReponseId implements Serializable {
    private Long test;
    private Long qcm;

    // Constructeurs, equals, hashCode
    public TestQCMReponseId() {}

    public TestQCMReponseId(Long test, Long qcm) {
        this.test = test;
        this.qcm = qcm;
    }

    // Getters et Setters
    public Long getTest() { return test; }
    public void setTest(Long test) { this.test = test; }

    public Long getQcm() { return qcm; }
    public void setQcm(Long qcm) { this.qcm = qcm; }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        TestQCMReponseId that = (TestQCMReponseId) o;
        return test.equals(that.test) && qcm.equals(that.qcm);
    }

    @Override
    public int hashCode() {
        return 31 * test.hashCode() + qcm.hashCode();
    }
}