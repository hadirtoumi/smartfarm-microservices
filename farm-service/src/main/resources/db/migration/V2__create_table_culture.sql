CREATE TABLE culture (
                         id int AUTO_INCREMENT PRIMARY KEY,
                         nom varchar(100) NOT NULL,
                         date_semis date DEFAULT NULL,
                         date_recolte_prevue date DEFAULT NULL,
                         parcelle_id int NOT NULL,
                         CONSTRAINT fk_culture_parcelle FOREIGN KEY (parcelle_id) REFERENCES parcelle(id)
) ENGINE=InnoDB;