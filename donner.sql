-- =========================
-- DONNÉES DE RÉFÉRENCE
-- =========================

-- BRANCHE
INSERT INTO branche (nom) VALUES
('Informatique'),
('Finance'),
('Ressources Humaines');

-- LANGUES
INSERT INTO langue (nom) VALUES
('Français'),
('Anglais'),
('Malagasy');

-- CATÉGORIES DE PERSONNEL
INSERT INTO categorie_personnel (nom, description) VALUES
('Ouvrier', 'Personnel d exécution'),
('Employé', 'Personnel administratif'),
('Technicien', 'Technicien / TAM'),
('Cadre', 'Personnel cadre'),
('Dirigeant', 'Direction générale');

-- EMPLOYÉS
INSERT INTO employees (
    first_name, last_name, email, phone_number, address,
    cin_number, position, category, hire_date, birth_date, profile_photo_path
) VALUES
('Jean',  'Dupont',  'jean.dupont@example.com',  '+261320000001', 'Antananarivo',
 'CIN123456', 'Développeur Java', 'TECHNICIEN', '2022-01-10', '1990-05-15', NULL),
('Marie', 'Randria', 'marie.randria@example.com', '+261320000002', 'Antsirabe',
 'CIN654321', 'Responsable RH',   'CADRE',      '2021-09-01', '1988-08-20', NULL);

-- PROFILS (pour la partie recrutement / RH)
INSERT INTO profil (
    nom, prenom, ddn, sary, email, telephone, cv, localisation, date_creation
) VALUES
('Rakoto', 'Andry',  '1995-03-10', NULL, 'andry.rakoto@example.com', '+261330000001',
 'cv_andry.pdf',  'Antananarivo', NOW()),
('Rasoa',  'Lova',   '1997-07-22', NULL, 'lova.rasoa@example.com',  '+261330000002',
 'cv_lova.pdf',   'Fianarantsoa', NOW());

-- DIPLÔMES
INSERT INTO diplome (id_branche, ordre_niveau, niveau) VALUES
(1, 1, 'BAC_3'),
(1, 2, 'BAC_5'),
(2, 1, 'BAC_3');

-- PROFIL_DIPLOME
INSERT INTO profil_diplome (id_profil, id_diplome, annee_obtention, etablissement) VALUES
(1, 1, 2017, 'Université d Antananarivo'),
(1, 2, 2019, 'INSCAE'),
(2, 1, 2018, 'Université de Fianarantsoa');

-- EXPÉRIENCES
INSERT INTO experience (poste, entreprise, description, date_debut, date_fin) VALUES
('Développeur Junior', 'Société X', 'Développement d applications web', '2018-01-01', '2020-12-31'),
('Assistante RH',      'Société Y', 'Gestion administrative RH',        '2019-02-01', '2022-01-31');

-- PROFIL_EXPERIENCE
INSERT INTO profil_experience (id_profil, id_experience) VALUES
(1, 1),
(2, 2);

-- ANNONCES
INSERT INTO annonce (
    titre, description, id_branche, localisation, recrute,
    date_publication, date_fin, id_diplome_requis,
    annees_experience_requises, id_langue_requise, niveau_langue_minimum
) VALUES
('Développeur Java Junior',
 'Poste de développeur Java pour projets internes.',
 1, 'Antananarivo', 1,
 NOW(), DATE_ADD(NOW(), INTERVAL 30 DAY),
 1, 1, 2, 'INTERMEDIAIRE'),
('Chargé RH',
 'Chargé de recrutement et administration du personnel.',
 3, 'Antananarivo', 1,
 NOW(), DATE_ADD(NOW(), INTERVAL 45 DAY),
 2, 2, 1, 'DEBUTANT');

-- CANDIDATURES
INSERT INTO candidature (id_annonce, id_profil, date_candidature, statut) VALUES
(1, 1, NOW(), 'EN_ATTENTE'),
(2, 2, NOW(), 'EN_ATTENTE');

-- PRÉSENCES (Presence RH basée sur Profil)
INSERT INTO presence (
    profil_id, date_heure, type,
    est_en_retard, est_en_pause, est_heure_sup,
    duree_minutes, commentaire
) VALUES
(1, NOW(), 'pointage', 0, 0, 0, 480, 'Journée complète'),
(1, DATE_SUB(NOW(), INTERVAL 1 DAY), 'retard', 1, 0, 0, 30, 'Retard trafic'),
(2, NOW(), 'pointage', 0, 0, 1, 540, 'Heures sup pour clôture paie');

-- CONGÉS (Conge RH)
INSERT INTO conge (profil_id, type, date_debut, date_fin, motif, statut) VALUES
(1, 'payé',       '2025-01-10', '2025-01-14', 'Vacances annuelles', 'validé'),
(2, 'maladie',    '2025-02-01', '2025-02-03', 'Grippe',             'demandé');

-- PAIE RH (Paie)
INSERT INTO paie (
    profil_id, date_paie, salaire_brut, retenues,
    net_a_payer, primes, avances, heures_supp, absences
) VALUES
(1, '2025-01-31', 1500000, 300000, 1200000, 100000, 0, 50000, 0),
(2, '2025-01-31', 1800000, 360000, 1440000, 150000, 50000, 0, 0);

-- CONTRACTS (liés aux employees)
INSERT INTO contracts (
    employee_id, contract_type, start_date, end_date,
    trial_period_days, base_salary, position, department,
    contract_file_url, notes, status, created_at, updated_at
) VALUES
(1, 'CDI', '2022-01-10', NULL, 90, 1500000, 'Développeur Java', 'IT',
 NULL, 'Contrat initial', 'ACTIVE', '2022-01-10', '2022-01-10'),
(2, 'CDI', '2021-09-01', NULL, 60, 1800000, 'Responsable RH', 'RH',
 NULL, 'Contrat initial', 'ACTIVE', '2021-09-01', '2021-09-01');

-- LEAVE_REQUESTS (liés aux employees)
INSERT INTO leave_requests (
    employee_id, leave_type, start_date, end_date,
    duration_days, reason, status, comment,
    approved_by, request_date, decision_date
) VALUES
(1, 'PAID_LEAVE', '2025-03-01', '2025-03-05', 5, 'Vacances', 'APPROVED',
 'Approuvé par RH', 2, '2025-02-10', '2025-02-12'),
(2, 'SICK_LEAVE', '2025-04-02', '2025-04-04', 3, 'Maladie', 'PENDING',
 NULL, NULL, '2025-03-25', NULL);

-- ATTENDANCES (liés aux employees)
INSERT INTO attendances (
    employee_id, attendance_date, time_in, time_out,
    is_present, is_late, left_early, is_overtime,
    notes, status, created_at, updated_at
) VALUES
(1, '2025-02-28', '2025-02-28 08:00:00', '2025-02-28 17:00:00',
 1, 0, 0, 0, 'Journée normale', 'PRESENT', NOW(), NOW()),
(2, '2025-02-28', '2025-02-28 08:30:00', '2025-02-28 17:30:00',
 1, 1, 0, 1, 'Retard + heures sup', 'LATE', NOW(), NOW());