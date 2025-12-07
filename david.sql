-- =====================================================================
-- EMPLOYEE (Employee.java)
-- =====================================================================
CREATE TABLE employees (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    first_name           VARCHAR(255) NOT NULL,
    last_name            VARCHAR(255) NOT NULL,
    email                VARCHAR(255) NOT NULL UNIQUE,
    phone_number         VARCHAR(50),
    address              VARCHAR(255),
    cin_number           VARCHAR(100),
    position             VARCHAR(255),
    category             VARCHAR(50),
    hire_date            DATE,
    birth_date           DATE,
    profile_photo_path   VARCHAR(500)
);

-- =====================================================================
-- ATTENDANCE (Attendance.java)
-- =====================================================================
CREATE TABLE attendances (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    employee_id        BIGINT NOT NULL,
    attendance_date    DATE,
    time_in            DATETIME,
    time_out           DATETIME,
    is_present         BIT NOT NULL DEFAULT 1,
    is_late            BIT NOT NULL DEFAULT 0,
    left_early         BIT NOT NULL DEFAULT 0,
    is_overtime        BIT NOT NULL DEFAULT 0,
    notes              VARCHAR(1000),
    status             VARCHAR(50),
    created_at         DATETIME,
    updated_at         DATETIME,
    CONSTRAINT fk_attendance_employee
        FOREIGN KEY (employee_id) REFERENCES employees(id)
);

-- =====================================================================
-- PAYROLL + PAYROLL_ITEM (Payroll.java)
-- =====================================================================
CREATE TABLE payrolls (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    employee_id           BIGINT NOT NULL,
    period                DATE NOT NULL,
    base_salary           DOUBLE NOT NULL,
    overtime_pay          DOUBLE NOT NULL DEFAULT 0,
    bonus                 DOUBLE NOT NULL DEFAULT 0,
    commissions           DOUBLE NOT NULL DEFAULT 0,
    other_earnings        DOUBLE NOT NULL DEFAULT 0,
    cnaps                 DOUBLE NOT NULL DEFAULT 0,
    ostie                 DOUBLE NOT NULL DEFAULT 0,
    irsa                  DOUBLE NOT NULL DEFAULT 0,
    social_security       DOUBLE NOT NULL DEFAULT 0,
    other_deductions      DOUBLE NOT NULL DEFAULT 0,
    paid_leave_days       INT NOT NULL DEFAULT 0,
    unpaid_leave_days     INT NOT NULL DEFAULT 0,
    leave_deduction       DOUBLE NOT NULL DEFAULT 0,
    gross_salary          DOUBLE NOT NULL DEFAULT 0,
    total_deductions      DOUBLE NOT NULL DEFAULT 0,
    net_salary            DOUBLE NOT NULL DEFAULT 0,
    status                VARCHAR(50),
    notes                 VARCHAR(1000),
    payslip_url           VARCHAR(1000),
    CONSTRAINT fk_payroll_employee
        FOREIGN KEY (employee_id) REFERENCES employees(id)
);

CREATE TABLE payroll_items (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    payroll_id           BIGINT NOT NULL,
    description          VARCHAR(255),
    amount               DOUBLE NOT NULL,
    type                 VARCHAR(50),
    is_recurring         BIT NOT NULL DEFAULT 0,
    notes                VARCHAR(1000),
    CONSTRAINT fk_payroll_item_payroll
        FOREIGN KEY (payroll_id) REFERENCES payrolls(id)
);

-- =====================================================================
-- DOCUMENT EMPLOYE (Document.java)
-- =====================================================================
CREATE TABLE documents (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    file_name      VARCHAR(255),
    file_type      VARCHAR(100),
    file_path      VARCHAR(1000),
    description    VARCHAR(1000),
    upload_date    DATETIME,
    employee_id    BIGINT NOT NULL,
    CONSTRAINT fk_document_employee
        FOREIGN KEY (employee_id) REFERENCES employees(id)
);

-- =====================================================================
-- ANNONCE (Annonce.java)
-- =====================================================================
CREATE TABLE annonce (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    titre                       VARCHAR(255) NOT NULL,
    description                 TEXT NOT NULL,
    id_branche                  BIGINT,
    localisation                VARCHAR(255),
    recrute                     BIT NOT NULL DEFAULT 0,
    date_publication            DATETIME,
    date_fin                    DATETIME,
    id_diplome_requis           BIGINT,
    annees_experience_requises  INT NOT NULL DEFAULT 0,
    id_langue_requise           BIGINT,
    niveau_langue_minimum       VARCHAR(50),
    CONSTRAINT fk_annonce_branche
        FOREIGN KEY (id_branche) REFERENCES branche(id),
    CONSTRAINT fk_annonce_diplome
        FOREIGN KEY (id_diplome_requis) REFERENCES diplome(id),
    CONSTRAINT fk_annonce_langue
        FOREIGN KEY (id_langue_requise) REFERENCES langue(id)
);

-- =====================================================================
-- BRANCHE (Branche.java)
-- =====================================================================
CREATE TABLE branche (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    nom        VARCHAR(255) NOT NULL UNIQUE
);

-- =====================================================================
-- LANGUE (Langue.java)
-- =====================================================================
CREATE TABLE langue (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    nom        VARCHAR(255) NOT NULL UNIQUE
);

-- =====================================================================
-- DIPLOME (Diplome.java)
-- =====================================================================
CREATE TABLE diplome (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    id_branche     BIGINT NOT NULL,
    ordre_niveau   INT NOT NULL,
    niveau         VARCHAR(50) NOT NULL,
    CONSTRAINT fk_diplome_branche
        FOREIGN KEY (id_branche) REFERENCES branche(id)
);

-- =====================================================================
-- PROFIL (Profil.java)
-- =====================================================================
CREATE TABLE profil (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    nom            VARCHAR(255) NOT NULL,
    prenom         VARCHAR(255) NOT NULL,
    ddn            DATE NOT NULL,
    sary           VARCHAR(500),
    email          VARCHAR(255) NOT NULL UNIQUE,
    telephone      VARCHAR(50),
    cv             VARCHAR(500),
    localisation   VARCHAR(255),
    date_creation  DATETIME
);

-- =====================================================================
-- EXPERIENCE (Experience.java)
-- =====================================================================
CREATE TABLE experience (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    poste        VARCHAR(255) NOT NULL,
    entreprise   VARCHAR(255) NOT NULL,
    description  TEXT,
    date_debut   DATE NOT NULL,
    date_fin     DATE
);

-- =====================================================================
-- PROFIL_DIPLOME (ProfilDiplome.java)
-- =====================================================================
CREATE TABLE profil_diplome (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    id_profil        BIGINT NOT NULL,
    id_diplome       BIGINT NOT NULL,
    annee_obtention  INT,
    etablissement    VARCHAR(255),
    CONSTRAINT fk_profil_diplome_profil
        FOREIGN KEY (id_profil) REFERENCES profil(id),
    CONSTRAINT fk_profil_diplome_diplome
        FOREIGN KEY (id_diplome) REFERENCES diplome(id)
);

-- =====================================================================
-- PROFIL_EXPERIENCE (ProfilExperience.java)
-- =====================================================================
CREATE TABLE profil_experience (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    id_profil      BIGINT NOT NULL,
    id_experience  BIGINT NOT NULL,
    CONSTRAINT fk_profil_experience_profil
        FOREIGN KEY (id_profil) REFERENCES profil(id),
    CONSTRAINT fk_profil_experience_experience
        FOREIGN KEY (id_experience) REFERENCES experience(id)
);

-- =====================================================================
-- CANDIDATURE (Candidature.java)
-- =====================================================================
CREATE TABLE candidature (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    id_annonce         BIGINT,
    id_profil          BIGINT,
    date_candidature   DATETIME,
    statut             VARCHAR(50),
    CONSTRAINT fk_candidature_annonce
        FOREIGN KEY (id_annonce) REFERENCES annonce(id),
    CONSTRAINT fk_candidature_profil
        FOREIGN KEY (id_profil) REFERENCES profil(id)
);

-- =====================================================================
-- CANDIDAT_QUALIFIE (CandidatQualifie.java)
-- =====================================================================
CREATE TABLE candidat_qualifie (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    id_candidature        BIGINT,
    id_annonce            BIGINT,
    id_profil             BIGINT,
    date_qualification    DATETIME,
    motif_qualification   VARCHAR(1000),
    CONSTRAINT fk_cq_candidature
        FOREIGN KEY (id_candidature) REFERENCES candidature(id),
    CONSTRAINT fk_cq_annonce
        FOREIGN KEY (id_annonce) REFERENCES annonce(id),
    CONSTRAINT fk_cq_profil
        FOREIGN KEY (id_profil) REFERENCES profil(id)
);

-- =====================================================================
-- ENTRETIENT (Entretien.java)
-- =====================================================================
CREATE TABLE entretien (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    id_candidature   BIGINT,
    datetime_debut   DATETIME NOT NULL,
    datetime_fin     DATETIME NOT NULL,
    lieu             VARCHAR(255),
    notes            TEXT,
    statut           VARCHAR(50),
    CONSTRAINT fk_entretien_candidature
        FOREIGN KEY (id_candidature) REFERENCES candidature(id)
);

-- =====================================================================
-- EVALUATION (Evaluation.java)
-- =====================================================================
CREATE TABLE evaluation (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    id_entretien      BIGINT,
    note              INT NOT NULL DEFAULT 0,
    date_evaluation   DATETIME,
    CONSTRAINT fk_evaluation_entretien
        FOREIGN KEY (id_entretien) REFERENCES entretien(id)
);

-- =====================================================================
-- HISTORIQUE_CANDIDATURE (HistoriqueCandidature.java)
-- =====================================================================
CREATE TABLE historique_candidature (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    id_candidature    BIGINT,
    ancien_statut     VARCHAR(100),
    nouveau_statut    VARCHAR(100),
    date_changement   DATETIME,
    motif_changement  VARCHAR(1000),
    id_utilisateur    BIGINT,
    CONSTRAINT fk_hist_candidature
        FOREIGN KEY (id_candidature) REFERENCES candidature(id),
    CONSTRAINT fk_hist_user
        FOREIGN KEY (id_utilisateur) REFERENCES users(id)
);

-- =====================================================================
-- CONTRACT (Contract.java)
-- =====================================================================
CREATE TABLE contracts (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    employee_id       BIGINT NOT NULL,
    contract_type     VARCHAR(50),
    start_date        DATE,
    end_date          DATE,
    trial_period_days INT,
    base_salary       DOUBLE,
    position          VARCHAR(255),
    department        VARCHAR(255),
    contract_file_url VARCHAR(1000),
    notes             VARCHAR(1000),
    status            VARCHAR(50),
    created_at        DATE,
    updated_at        DATE,
    CONSTRAINT fk_contract_employee
        FOREIGN KEY (employee_id) REFERENCES employees(id)
);

-- =====================================================================
-- CONTRAT_ESSAIS (ContratEssais.java)
-- =====================================================================
CREATE TABLE contrat_essais (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    id_candidature     BIGINT,
    id_annonce         BIGINT,
    id_profil          BIGINT,
    date_debut_essai   DATE,
    date_fin_essai     DATE,
    salaire_essai      DOUBLE,
    statut             VARCHAR(50),
    date_creation      DATETIME
);

-- =====================================================================
-- LEAVE_REQUEST (LeaveRequest.java)
-- =====================================================================
CREATE TABLE leave_requests (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    employee_id      BIGINT NOT NULL,
    leave_type       VARCHAR(50),
    start_date       DATE,
    end_date         DATE,
    duration_days    INT,
    reason           VARCHAR(1000),
    status           VARCHAR(50),
    comment          VARCHAR(1000),
    approved_by      BIGINT,
    request_date     DATE,
    decision_date    DATE,
    CONSTRAINT fk_leave_employee
        FOREIGN KEY (employee_id) REFERENCES employees(id),
    CONSTRAINT fk_leave_approved_by
        FOREIGN KEY (approved_by) REFERENCES employees(id)
);

-- =====================================================================
-- ENTITES RH (model/rh)
-- =====================================================================

-- CategoriePersonnel.java
CREATE TABLE categorie_personnel (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    nom          VARCHAR(255) NOT NULL UNIQUE,
    description  VARCHAR(1000)
);

-- Conge.java
CREATE TABLE conge (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    profil_id    BIGINT,
    type         VARCHAR(100) NOT NULL,
    date_debut   DATE,
    date_fin     DATE,
    motif        VARCHAR(1000),
    statut       VARCHAR(50),
    CONSTRAINT fk_conge_profil
        FOREIGN KEY (profil_id) REFERENCES profil(id)
);

-- Contrat.java (RH, différent de contracts)
CREATE TABLE contrat (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    profil_id       BIGINT,
    type            VARCHAR(100) NOT NULL,
    date_debut      DATE,
    date_fin        DATE,
    periode_essai   VARCHAR(255),
    renouvelable    BIT NOT NULL DEFAULT 0,
    CONSTRAINT fk_contrat_profil
        FOREIGN KEY (profil_id) REFERENCES profil(id)
);

-- DocumentRH.java
CREATE TABLE document_rh (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    profil_id       BIGINT,
    type            VARCHAR(100) NOT NULL,
    chemin_fichier  VARCHAR(1000),
    date_ajout      DATE,
    CONSTRAINT fk_document_rh_profil
        FOREIGN KEY (profil_id) REFERENCES profil(id)
);

-- Paie.java (RH, basé sur Profil)
CREATE TABLE paie (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    profil_id     BIGINT,
    date_paie     DATE,
    salaire_brut  DOUBLE,
    retenues      DOUBLE,
    net_a_payer   DOUBLE,
    primes        DOUBLE,
    avances       DOUBLE,
    heures_supp   DOUBLE,
    absences      DOUBLE,
    CONSTRAINT fk_paie_profil
        FOREIGN KEY (profil_id) REFERENCES profil(id)
);

-- Presence.java (RH, basé sur Profil)
CREATE TABLE presence (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    profil_id      BIGINT,
    date_heure     DATETIME,
    type           VARCHAR(100),
    est_en_retard  BIT NOT NULL DEFAULT 0,
    est_en_pause   BIT NOT NULL DEFAULT 0,
    est_heure_sup  BIT NOT NULL DEFAULT 0,
    duree_minutes  INT,
    commentaire    VARCHAR(1000),
    CONSTRAINT fk_presence_profil
        FOREIGN KEY (profil_id) REFERENCES profil(id)
);

-- =====================================================================
-- INDEXS RECOMMANDÉS
-- =====================================================================
CREATE INDEX idx_emp_email            ON employees(email);
CREATE INDEX idx_emp_category         ON employees(category);

CREATE INDEX idx_att_employee         ON attendances(employee_id);
CREATE INDEX idx_att_date             ON attendances(attendance_date);

CREATE INDEX idx_pay_employee         ON payrolls(employee_id);
CREATE INDEX idx_pay_period           ON payrolls(period);

CREATE INDEX idx_doc_employee         ON documents(employee_id);

CREATE INDEX idx_annonce_branche      ON annonce(id_branche);
CREATE INDEX idx_annonce_date_pub     ON annonce(date_publication);

CREATE INDEX idx_candidature_annonce  ON candidature(id_annonce);
CREATE INDEX idx_candidature_profil   ON candidature(id_profil);

CREATE INDEX idx_entretien_candidature ON entretien(id_candidature);

CREATE INDEX idx_leave_employee       ON leave_requests(employee_id);
CREATE INDEX idx_leave_status         ON leave_requests(status);

CREATE INDEX idx_conge_profil         ON conge(profil_id);
CREATE INDEX idx_contrat_profil       ON contrat(profil_id);
CREATE INDEX idx_presence_profil      ON presence(profil_id);
CREATE INDEX idx_paie_profil          ON paie(profil_id);