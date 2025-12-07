-- Insertion des rôles
INSERT INTO role (nom) VALUES 
('Candidat'),
('Recruteur'),
('Administrateur'),
('Employee');

-- Insertion des branches
INSERT INTO branche (nom) VALUES 
('Informatique'),
('Marketing'),
('Finance'),
('Ressources Humaines'),
('Ingénierie');

-- Insertion des diplômes
INSERT INTO diplome (id_branche, ordre_niveau, niveau) VALUES 
(1, 1, 'Bac_3'), -- Licence Informatique
(1, 2, 'Bac_5'), -- Master Informatique
(2, 1, 'Bac_3'), -- Licence Marketing
(3, 2, 'Bac_5'), -- Master Finance
(4, 1, 'Bac_3'); -- Licence RH

-- Insertion des langues
INSERT INTO langue (nom) VALUES 
('Français'),
('Anglais'),
('Espagnol'),
('Allemand'),
('Chinois');

-- Insertion des profils
INSERT INTO profil (nom, prenom, ddn, email, telephone, localisation) VALUES 
('Martin', 'Pierre', '1990-05-15', 'pierre.martin@email.com', '0123456789', 'Paris'),
('Dubois', 'Marie', '1988-08-22', 'marie.dubois@email.com', '0987654321', 'Lyon'),
('David', 'Heriniaina', '1988-08-22', 'admin@gmail.com', '0987654321', 'Paris');


-- 7. Insertion des utilisateurs
INSERT INTO user (id_profil, login, mdp, id_role) VALUES 
(1, 'pierre.martin', 'mdp123', 1),
(2, 'marie.dubois', 'mdp456', 2),
(2, 'admin', 'admin', 3);


-- Insertion des annonces
INSERT INTO annonce (titre, description, id_branche, localisation, recrute, date_fin, id_diplome_requis, annees_experience_requises, id_langue_requise, niveau_langue_minimum) VALUES 
('Développeur Fullstack JavaScript', 'Nous recherchons un développeur fullstack expérimenté pour rejoindre notre équipe technique. Compétences requises: React, Node.js, MongoDB.', 1, 'Paris', TRUE, '2024-12-31 23:59:59', 2, 3, 2, 'Intermediaire'),
('Chef de Projet Marketing Digital', 'Poste de chef de projet pour gérer nos campagnes digitales. Expérience en SEO, SEM et réseaux sociaux requise.', 2, 'Lyon', TRUE, '2024-11-30 23:59:59', 3, 5, 2, 'Avance');

-- QCM pour la branche Informatique
INSERT INTO QCM (question, options, reponse_correcte, id_branche) VALUES 
('Quelle est la complexité temporelle de l''algorithme QuickSort dans le pire des cas?', '["O(n)", "O(n log n)", "O(n²)", "O(log n)"]', 'O(n²)', 1),
('Qu''est-ce qu''une closure en JavaScript?', '["Une fonction qui a accès à son scope parent", "Une méthode de fermeture d''application", "Un type de variable globale", "Une fonction anonyme"]', 'Une fonction qui a accès à son scope parent', 1),
('Quel protocole est utilisé pour les emails?', '["HTTP", "FTP", "SMTP", "TCP"]', 'SMTP', 1),
('Qu''est-ce que le polymorphisme en POO?', '["Capacité d''une fonction à traiter différents types", "Héritage multiple", "Encapsulation de données", "Abstraction de classes"]', 'Capacité d''une fonction à traiter différents types', 1),
('Quelle base de données est NoSQL?', '["MySQL", "PostgreSQL", "MongoDB", "Oracle"]', 'MongoDB', 1);

-- QCM pour la branche Marketing
INSERT INTO QCM (question, options, reponse_correcte, id_branche) VALUES 
('Qu''est-ce que le KPI?', '["Key Performance Indicator", "Key Profit Index", "Knowledge Performance Interface", "Key Product Information"]', 'Key Performance Indicator', 2),
('Quelle plateforme est principalement utilisée pour le B2B?', '["Instagram", "TikTok", "LinkedIn", "Facebook"]', 'LinkedIn', 2),
('Qu''est-ce que le SEO?', '["Search Engine Optimization", "Social Engagement Optimization", "Sales Efficiency Operation", "Search Experience Operation"]', 'Search Engine Optimization', 2),
('Quel est l''objectif principal du marketing automation?', '["Automatiser les processus marketing", "Réduire les coûts publicitaires", "Augmenter les followers", "Créer du contenu automatique"]', 'Automatiser les processus marketing', 2),
('Qu''est-ce qu''un CTA?', '["Call To Action", "Click Through Analysis", "Content Targeting Algorithm", "Customer Tracking Application"]', 'Call To Action', 2);

-- QCM pour la branche Finance
INSERT INTO QCM (question, options, reponse_correcte, id_branche) VALUES 
('Qu''est-ce que la VAN?', '["Valeur Actuelle Nette", "Volume d''Affaires Net", "Valeur Ajoutée Nette", "Variable d''Ajustement Numérique"]', 'Valeur Actuelle Nette', 3),
('Quel ratio mesure la rentabilité?', '["Ratio de liquidité", "ROE (Return on Equity)", "Ratio d''endettement", "Ratio de rotation"]', 'ROE (Return on Equity)', 3),
('Qu''est-ce que l''EBITDA?', '["Bénéfice avant intérêts, impôts, dépréciation et amortissement", "Excédent Brut d''Exploitation", "Équilibre Budgétaire", "Estimation des Bénéfices"]', 'Bénéfice avant intérêts, impôts, dépréciation et amortissement', 3),
('Quel est l''objectif de l''analyse technique?', '["Prédire les mouvements de prix", "Analyser les états financiers", "Évaluer les risques", "Calculer les impôts"]', 'Prédire les mouvements de prix', 3),
('Qu''est-ce qu''un hedge fund?', '["Fonds d''investissement alternatif", "Fonds de couverture", "Fonds de pension", "Fonds indiciel"]', 'Fonds d''investissement alternatif', 3);

-- QCM pour la branche Ressources Humaines
INSERT INTO QCM (question, options, reponse_correcte, id_branche) VALUES 
('Qu''est-ce que le turnover?', '["Taux de rotation du personnel", "Chiffre d''affaires", "Bénéfice net", "Productivité moyenne"]', 'Taux de rotation du personnel', 4),
('Quel est l''objectif de l''onboarding?', '["Intégration des nouveaux employés", "Formation continue", "Évaluation des performances", "Recrutement externe"]', 'Intégration des nouveaux employés', 4),
('Qu''est-ce que la GPEC?', '["Gestion Prévisionnelle des Emplois et Compétences", "Gestion du Personnel et des Contrats", "Guide des Pratiques d''Embauche", "Gestion des Performances et Évaluations"]', 'Gestion Prévisionnelle des Emplois et Compétences', 4),
('Quel type d''entretien évalue les compétences comportementales?', '["Entretien technique", "Entretien de mise en situation", "Entretien structuré", "Entretien non-directif"]', 'Entretien de mise en situation', 4),
('Qu''est-ce que le présentéisme?', '["Être présent au travail mais peu productif", "Absentéisme fréquent", "Travail à distance", "Heures supplémentaires"]', 'Être présent au travail mais peu productif', 4);

-- QCM pour la branche Ingénierie
INSERT INTO QCM (question, options, reponse_correcte, id_branche) VALUES 
('Qu''est-ce que la résistance des matériaux?', '["Étude de la résistance des structures", "Propriété électrique", "Dureté superficielle", "Conductivité thermique"]', 'Étude de la résistance des structures', 5),
('Quel principe décrit la conservation de l''énergie?', '["Premier principe de la thermodynamique", "Loi de Newton", "Principe d''Archimède", "Loi de Fourier"]', 'Premier principe de la thermodynamique', 5),
('Qu''est-ce qu''un PID?', '["Contrôleur Proportionnel Intégral Dérivé", "Process Identification Device", "Pressure Indicator Display", "Programmable Interface Device"]', 'Contrôleur Proportionnel Intégral Dérivé', 5),
('Quelle norme qualité est utilisée en manufacturing?', '["ISO 9001", "ISO 14001", "ISO 27001", "ISO 45001"]', 'ISO 9001', 5),
('Qu''est-ce que la CAD?', '["Conception Assistée par Ordinateur", "Computer Aided Design", "Calcul Automatique de Données", "Contrôle Automatique de Défauts"]', 'Computer Aided Design', 5);