-- Désactiver temporairement les contraintes
SET FOREIGN_KEY_CHECKS = 0;

-- DELETE dans le même ordre
DELETE FROM contrat_essais;
DELETE FROM candidat_qualifie;
DELETE FROM test_qcm_reponse;
DELETE FROM test_qcm;
DELETE FROM QCM;
DELETE FROM evaluation;
DELETE FROM entretien;
DELETE FROM candidature;
DELETE FROM annonce;
DELETE FROM profil_langue;
DELETE FROM profil_experience;
DELETE FROM profil_diplome;
DELETE FROM user;
DELETE FROM profil;
DELETE FROM experience;
DELETE FROM langue;
DELETE FROM diplome;
DELETE FROM branche;
DELETE FROM role;

-- Réactiver les contraintes
SET FOREIGN_KEY_CHECKS = 1;

-- Réinitialiser les auto-incréments
ALTER TABLE contrat_essais AUTO_INCREMENT = 1;
ALTER TABLE candidat_qualifie AUTO_INCREMENT = 1;
ALTER TABLE test_qcm_reponse AUTO_INCREMENT = 1;
ALTER TABLE test_qcm AUTO_INCREMENT = 1;
ALTER TABLE QCM AUTO_INCREMENT = 1;
ALTER TABLE evaluation AUTO_INCREMENT = 1;
ALTER TABLE entretien AUTO_INCREMENT = 1;
ALTER TABLE candidature AUTO_INCREMENT = 1;
ALTER TABLE annonce AUTO_INCREMENT = 1;
ALTER TABLE profil_langue AUTO_INCREMENT = 1;
ALTER TABLE profil_experience AUTO_INCREMENT = 1;
ALTER TABLE profil_diplome AUTO_INCREMENT = 1;
ALTER TABLE user AUTO_INCREMENT = 1;
ALTER TABLE profil AUTO_INCREMENT = 1;
ALTER TABLE experience AUTO_INCREMENT = 1;
ALTER TABLE langue AUTO_INCREMENT = 1;
ALTER TABLE diplome AUTO_INCREMENT = 1;
ALTER TABLE branche AUTO_INCREMENT = 1;
ALTER TABLE role AUTO_INCREMENT = 1;