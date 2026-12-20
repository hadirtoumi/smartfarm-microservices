CREATE TABLE mesure (
                        id int AUTO_INCREMENT PRIMARY KEY,
                        valeur double NOT NULL,
                        date_mesure datetime(6) NOT NULL,
                        capteur_id int NOT NULL,
                        CONSTRAINT fk_mesure_capteur FOREIGN KEY (capteur_id) REFERENCES capteur(id)
) ENGINE=InnoDB;