CREATE TABLE intervention (
                              id int AUTO_INCREMENT PRIMARY KEY,
                              type varchar(30) NOT NULL,
                              description varchar(500) DEFAULT NULL,
                              statut varchar(30) NOT NULL,
                              date_prevue datetime(6) DEFAULT NULL,
                              date_creation datetime(6) NOT NULL,
                              origine varchar(20) NOT NULL,
                              parcelle_id int NOT NULL
) ENGINE=InnoDB;