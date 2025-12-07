CREATE TABLE categorie_personnel (
    id BIGINT PRIMARY KEY AUTO_INCREMENT,
    nom VARCHAR(255) NOT NULL UNIQUE,
    description VARCHAR(255)
);
