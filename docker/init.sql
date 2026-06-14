-- Ce fichier est exécuté automatiquement au premier démarrage de MySQL
 
-- Donner tous les droits à l'utilisateur depuis n'importe quelle adresse réseau
CREATE USER IF NOT EXISTS 'etudiant'@'%' IDENTIFIED BY 'etudiant123';
GRANT ALL PRIVILEGES ON studentdb.* TO 'etudiant'@'%';
FLUSH PRIVILEGES;
 
CREATE DATABASE IF NOT EXISTS studentdb;
USE studentdb;
 
CREATE TABLE IF NOT EXISTS students (
    id     BIGINT       AUTO_INCREMENT PRIMARY KEY,
    name   VARCHAR(100) NOT NULL,
    email  VARCHAR(100) NOT NULL,
    course VARCHAR(100) NOT NULL
);
 
-- Quelques étudiants de test
INSERT INTO students (name, email, course) VALUES
    ('Ahmed Benali',   'ahmed@example.com',   'Informatique'),
    ('Sara Moukrim',   'sara@example.com',    'Mathématiques'),
    ('Karim Tazi',     'karim@example.com',   'Physique');