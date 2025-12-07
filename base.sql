CREATE DATABASE recrutement_db;
USE recrutement_db;

-- Table role
CREATE TABLE role (
    id INT PRIMARY KEY AUTO_INCREMENT,
    nom VARCHAR(255) NOT NULL
);


-- Table branche
CREATE TABLE branche (
    id INT PRIMARY KEY AUTO_INCREMENT,
    nom VARCHAR(255) NOT NULL
);

CREATE TABLE diplome (
    id INT PRIMARY KEY AUTO_INCREMENT,
    id_branche INT,
    ordre_niveau INT,
    niveau ENUM('Bac', 'Bac+2', 'Bac+3', 'Bac+4', 'Bac+5', 'Bac+6', 'Bac+7', 'Bac+8', 'Bac+9', 'Bac+10', 'Doctorat', 'Professorat'),
    FOREIGN KEY (id_branche) REFERENCES branche(id)
);

-- Table experience
CREATE TABLE experience (
    id INT PRIMARY KEY AUTO_INCREMENT,
    poste VARCHAR(255) NOT NULL,
    entreprise VARCHAR(255) NOT NULL,
    description TEXT,
    date_debut DATE NOT NULL,
    date_fin DATE NULL
);

-- Table langue
CREATE TABLE langue (
    id INT PRIMARY KEY AUTO_INCREMENT,
    nom VARCHAR(255) NOT NULL
);

-- Table profil
CREATE TABLE profil (
    id INT PRIMARY KEY AUTO_INCREMENT,
    nom VARCHAR(255) NOT NULL,
    prenom VARCHAR(255) NOT NULL,
    ddn DATE NOT NULL,
    sary VARCHAR(255),
    email VARCHAR(255) NOT NULL UNIQUE,
    telephone VARCHAR(20),
    cv VARCHAR(255),
    localisation VARCHAR(255),
    date_creation DATETIME DEFAULT CURRENT_TIMESTAMP
);

-- Table user
CREATE TABLE user (
    id INT PRIMARY KEY AUTO_INCREMENT,
    id_profil INT NULL,
    login VARCHAR(255) NOT NULL UNIQUE,
    mdp VARCHAR(255) NOT NULL,
    id_role INT NOT NULL,
    date_creation DATETIME DEFAULT CURRENT_TIMESTAMP,
    FOREIGN KEY (id_profil) REFERENCES profil(id),
    FOREIGN KEY (id_role) REFERENCES role(id)
);

-- Table profil_diplome
CREATE TABLE profil_diplome (
    id INT PRIMARY KEY AUTO_INCREMENT,
    id_profil INT NOT NULL,
    id_diplome INT NOT NULL,
    annee_obtention YEAR,
    etablissement VARCHAR(255),
    FOREIGN KEY (id_profil) REFERENCES profil(id) ON DELETE CASCADE,
    FOREIGN KEY (id_diplome) REFERENCES diplome(id) ON DELETE CASCADE
);

-- Table profil_experience
CREATE TABLE profil_experience (
    id INT PRIMARY KEY AUTO_INCREMENT,
    id_profil INT NOT NULL,
    id_experience INT NOT NULL,
    FOREIGN KEY (id_profil) REFERENCES profil(id) ON DELETE CASCADE,
    FOREIGN KEY (id_experience) REFERENCES experience(id) ON DELETE CASCADE
);

-- Table profil_langue
CREATE TABLE profil_langue (
    id INT PRIMARY KEY AUTO_INCREMENT, 
    id_profil INT,
    id_langue INT,
    niveau ENUM('Débutant', 'Intermédiaire', 'Avancé', 'Bilingue'),
    FOREIGN KEY (id_profil) REFERENCES profil(id) ON DELETE CASCADE,
    FOREIGN KEY (id_langue) REFERENCES langue(id) ON DELETE CASCADE
);

-- Table annonce
CREATE TABLE annonce (
    id INT PRIMARY KEY AUTO_INCREMENT,
    titre VARCHAR(255) NOT NULL,
    description TEXT NOT NULL,
    id_branche INT,
    localisation VARCHAR(255),
    recrute BOOLEAN DEFAULT FALSE,
    date_publication DATETIME DEFAULT CURRENT_TIMESTAMP,
    date_fin DATETIME,
    id_diplome_requis INT,
    annees_experience_requises INT DEFAULT 0,
    id_langue_requise INT,
    niveau_langue_minimum ENUM('Débutant', 'Intermédiaire', 'Avancé', 'Bilingue'),
    FOREIGN KEY (id_branche) REFERENCES branche(id),
    FOREIGN KEY (id_diplome_requis) REFERENCES diplome(id),
    FOREIGN KEY (id_langue_requise) REFERENCES langue(id)
);


-- Table candidature
CREATE TABLE candidature (
    id INT PRIMARY KEY AUTO_INCREMENT,
    id_annonce INT,
    id_profil INT,
    date_candidature DATETIME DEFAULT CURRENT_TIMESTAMP,
    statut ENUM('en attente', 'en revue', 'entretien', 'rejeté', 'accepté') DEFAULT 'en attente',
    FOREIGN KEY (id_annonce) REFERENCES annonce(id) ON DELETE CASCADE,
    FOREIGN KEY (id_profil) REFERENCES profil(id) ON DELETE CASCADE
);

-- Table entretien
CREATE TABLE entretien (
    id INT PRIMARY KEY AUTO_INCREMENT,
    id_candidature INT,
    datetime_debut DATETIME NOT NULL,
    datetime_fin DATETIME NOT NULL,
    lieu VARCHAR(255),
    notes TEXT,
    statut ENUM('faible', 'moyen', 'eleve'),
    FOREIGN KEY (id_candidature) REFERENCES candidature(id) ON DELETE CASCADE
);

-- Table evaluation
CREATE TABLE evaluation (
    id INT PRIMARY KEY AUTO_INCREMENT,
    id_entretien INT,
    note INT DEFAULT 0,
    date_evaluation DATETIME DEFAULT CURRENT_TIMESTAMP,
    FOREIGN KEY (id_entretien) REFERENCES entretien(id) ON DELETE CASCADE
);

-- Table QCM
CREATE TABLE QCM (
    id INT PRIMARY KEY AUTO_INCREMENT,
    question TEXT NOT NULL,
    options JSON NOT NULL, -- Stocke les choix multiples
    reponse_correcte VARCHAR(255) NOT NULL,
    id_branche INT,
    FOREIGN KEY (id_branche) REFERENCES branche(id)
);

-- Table test_qcm
CREATE TABLE test_qcm (
    id INT PRIMARY KEY AUTO_INCREMENT,
    id_candidature INT,
    date_test DATETIME DEFAULT CURRENT_TIMESTAMP,
    score INT DEFAULT 0,
    FOREIGN KEY (id_candidature) REFERENCES candidature(id) ON DELETE CASCADE
);

-- Table test_qcm_reponse
CREATE TABLE test_qcm_reponse (
    id_test INT,
    id_qcm INT,
    reponse_candidate VARCHAR(255),
    correct BOOLEAN,
    PRIMARY KEY (id_test, id_qcm),
    FOREIGN KEY (id_test) REFERENCES test_qcm(id) ON DELETE CASCADE,
    FOREIGN KEY (id_qcm) REFERENCES QCM(id) ON DELETE CASCADE
);

CREATE TABLE candidat_qualifie (
    id INT PRIMARY KEY AUTO_INCREMENT,
    id_candidature INT NOT NULL,
    id_annonce INT NOT NULL,
    id_profil INT NOT NULL,
    date_qualification DATETIME DEFAULT CURRENT_TIMESTAMP,
    motif_qualification VARCHAR(500),
    FOREIGN KEY (id_candidature) REFERENCES candidature(id) ON DELETE CASCADE,
    FOREIGN KEY (id_annonce) REFERENCES annonce(id) ON DELETE CASCADE,
    FOREIGN KEY (id_profil) REFERENCES profil(id) ON DELETE CASCADE
);


CREATE TABLE contrat_essais (
    id INT PRIMARY KEY AUTO_INCREMENT,
    id_candidature INT NOT NULL,
    id_annonce INT NOT NULL,
    id_profil INT NOT NULL,
    date_debut_essai DATE NOT NULL,
    date_fin_essai DATE NOT NULL,
    salaire_essai DECIMAL(10,2),
    statut ENUM('en cours', 'terminé', 'abandonné') DEFAULT 'en cours',
    date_creation DATETIME DEFAULT CURRENT_TIMESTAMP,
    FOREIGN KEY (id_candidature) REFERENCES candidature(id) ON DELETE CASCADE,
    FOREIGN KEY (id_annonce) REFERENCES annonce(id) ON DELETE CASCADE,
    FOREIGN KEY (id_profil) REFERENCES profil(id) ON DELETE CASCADE
);

CREATE TABLE historique_statut_candidature (
    id INT PRIMARY KEY AUTO_INCREMENT,
    id_candidature INT NOT NULL,
    ancien_statut VARCHAR(50),
    nouveau_statut VARCHAR(50) NOT NULL,
    date_changement DATETIME DEFAULT CURRENT_TIMESTAMP,
    motif_changement TEXT,
    id_utilisateur INT, -- Qui a fait le changement
    FOREIGN KEY (id_candidature) REFERENCES candidature(id) ON DELETE CASCADE
);

-- 1. Insertion des rôles
INSERT INTO role (nom) VALUES 
('Candidat'),
('Recruteur'),
('Administrateur');

-- 2. Insertion des branches
INSERT INTO branche (nom) VALUES 
('Informatique'),
('Marketing'),
('Finance');

-- 3. Insertion des diplômes
INSERT INTO diplome (id_branche, ordre_niveau, niveau) VALUES 
(1, 3, 'Bac'), -- Licence Informatique
(1, 5, 'Bac_2'),  -- Master Informatique
(2, 5, 'Bac_3'),  -- Master Marketing
(3, 5, 'Bac_4');  -- Master Finance

-- 4. Insertion des langues
INSERT INTO langue (nom) VALUES 
('Français'),
('Anglais'),
('Espagnol');

-- 5. Insertion des expériences
INSERT INTO experience (poste, entreprise, description, date_debut, date_fin) VALUES 
('Développeur Web', 'TechCorp', 'Développement frontend et backend', '2020-01-15', '2022-03-20'),
('Chef de projet', 'MarketPlus', 'Gestion de projets marketing', '2019-06-01', '2021-12-15');

-- 6. Insertion des profils
INSERT INTO profil (nom, prenom, ddn, email, telephone, localisation) VALUES 
('Martin', 'Pierre', '1990-05-15', 'pierre.martin@email.com', '0123456789', 'Paris');
('Dubois', 'Marie', '1988-08-22', 'marie.dubois@email.com', '0987654321', 'Lyon'),
('David', 'Heriniaina', '1988-08-22', 'admin@gmail.com', '0987654321', 'Paris');

-- 7. Insertion des utilisateurs
INSERT INTO user (id_profil, login, mdp, id_role) VALUES 
(1, 'pierre.martin', 'mdp123', 1),
(2, 'marie.dubois', 'mdp456', 2),
(2, 'admin', 'admin', 3);



-- 8. Insertion des annonces
INSERT INTO annonce (titre, description, id_branche, localisation, recrute,date_publication, date_fin, id_diplome_requis, annees_experience_requises, id_langue_requise, niveau_langue_minimum) VALUES 
('Developpeur React', 'Recherche développeur React expérimenté', 1, 'Paris', TRUE,"2024-01-12 23:59:59", '2024-12-31 23:59:59', 2, 2, 2, 'Intermediaire'),
('Chef de Projet Marketing', 'Poste de chef de projet marketing', 2, 'Lyon', TRUE,"2024-07-29 23:59:59", '2024-11-30 23:59:59', 3, 3, 2, 'Avance');

-- 9. Insertion des candidatures
INSERT INTO candidature (id_annonce, id_profil, statut) VALUES 
(1, 1, 'en attente'),
(2, 1, 'en revue');

-- 10. Insertion des entretiens
INSERT INTO entretien (id_candidature, datetime_debut, datetime_fin, lieu, statut) VALUES 
(1, '2024-06-15 10:00:00', '2024-06-15 11:00:00', 'Salle A', 'moyen');

-- 11. Insertion des évaluations
INSERT INTO evaluation (id_entretien, note) VALUES 
(1, 75);

-- 12. Insertion des QCM
INSERT INTO QCM (question, options, reponse_correcte, id_branche) VALUES 
('Quel langage est utilisé pour React?', '["Java", "JavaScript", "Python", "C++"]', 'JavaScript', 1);

-- 13. Insertion des tests QCM
INSERT INTO test_qcm (id_candidature, score) VALUES 
(1, 80);

-- 14. Insertion des réponses QCM
INSERT INTO test_qcm_reponse (id_test, id_qcm, reponse_candidate, correct) VALUES 
(1, 1, 'JavaScript', TRUE);

-- 15. Insertion des profils_diplomes
INSERT INTO profil_diplome (id_profil, id_diplome, annee_obtention, etablissement) VALUES 
(1, 2, 2020, 'Université Paris');

-- 16. Insertion des profils_experiences
INSERT INTO profil_experience (id_profil, id_experience) VALUES 
(1, 1);

-- 17. Insertion des profils_langues
INSERT INTO profil_langue (id_profil, id_langue, niveau) VALUES 
(1, 1, 'Bilingue'),
(1, 2, 'Avance');




SELECT a.* 
FROM annonce a
LEFT JOIN diplome d ON a.id_diplome_requis = d.id
LEFT JOIN langue l ON a.id_langue_requise = l.id
LEFT JOIN branche b ON a.id_branche = b.id
WHERE 
  (a.id_langue_requise = 2)
  AND ( a.id_diplome_requis = 2)
  AND (a.localisation LIKE CONCAT('%', 'Paris', '%'))
  AND ( a.id_branche = 1)
  AND ( a.recrute = 1)
  AND ( a.titre LIKE CONCAT('%', 'React', '%') OR 
        a.description LIKE CONCAT('%', 'React', '%'))
    AND (:experience IS NULL OR 
        (:experience = 0 AND a.annees_experience_requises BETWEEN 0 AND 2) OR
        (:experience = 3 AND a.annees_experience_requises BETWEEN 3 AND 5) OR
        (:experience = 6 AND a.annees_experience_requises BETWEEN 6 AND 10) OR
        (:experience = 11 AND a.annees_experience_requises >= 11))
ORDER BY a.date_publication DESC;