CREATE TABLE capteur (
                         id int AUTO_INCREMENT PRIMARY KEY,
                         reference varchar(50) NOT NULL,
                         type varchar(30) NOT NULL,
                         seuil_min double DEFAULT NULL,
                         seuil_max double DEFAULT NULL,
                         actif boolean NOT NULL DEFAULT true,
                         parcelle_id int NOT NULL,
                         UNIQUE KEY uk_capteur_reference (reference)
) ENGINE=InnoDB;