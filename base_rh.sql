
-- Table CategoriePersonnel
CREATE TABLE categorie_personnel (
    id BIGINT PRIMARY KEY AUTO_INCREMENT,
    nom VARCHAR(255) NOT NULL UNIQUE,
    description VARCHAR(255)
);

-- Table Conge
CREATE TABLE conge (
    id BIGINT PRIMARY KEY AUTO_INCREMENT,
    profil_id BIGINT,
    type VARCHAR(255) NOT NULL,
    date_debut DATE,
    date_fin DATE,
    motif VARCHAR(255),
    statut VARCHAR(50),
    FOREIGN KEY (profil_id) REFERENCES profil(id)
);

-- Table Contrat
CREATE TABLE contrat (
    id BIGINT PRIMARY KEY AUTO_INCREMENT,
    profil_id BIGINT,
    type VARCHAR(255) NOT NULL,
    date_debut DATE,
    date_fin DATE,
    periode_essai VARCHAR(255),
    renouvelable BOOLEAN,
    FOREIGN KEY (profil_id) REFERENCES profil(id)
);

-- Table DocumentRH
CREATE TABLE document_rh (
    id BIGINT PRIMARY KEY AUTO_INCREMENT,
    profil_id BIGINT,
    type VARCHAR(255) NOT NULL,
    chemin_fichier VARCHAR(255),
    date_ajout DATE,
    FOREIGN KEY (profil_id) REFERENCES profil(id)
);

-- Table Presence
CREATE TABLE presence (
    id BIGINT PRIMARY KEY AUTO_INCREMENT,
    profil_id BIGINT,
    date_heure DATETIME,
    type VARCHAR(255),
    est_en_retard BOOLEAN,
    est_en_pause BOOLEAN,
    est_heure_sup BOOLEAN,
    duree_minutes INT,
    commentaire VARCHAR(255),
    FOREIGN KEY (profil_id) REFERENCES profil(id)
);

-- Table Paie
CREATE TABLE paie (
    id BIGINT PRIMARY KEY AUTO_INCREMENT,
    profil_id BIGINT,
    date_paie DATE,
    salaire_brut DOUBLE,
    retenues DOUBLE,
    net_a_payer DOUBLE,
    primes DOUBLE,
    avances DOUBLE,
    heures_supp DOUBLE,
    absences DOUBLE,
    FOREIGN KEY (profil_id) REFERENCES profil(id)
);
