CREATE TABLE notification (
                              id int AUTO_INCREMENT PRIMARY KEY,
                              destinataire varchar(150) NOT NULL,
                              sujet varchar(200) NOT NULL,
                              message varchar(1000) NOT NULL,
                              date_envoi datetime(6) NOT NULL,
                              parcelle_id int DEFAULT NULL,
                              statut varchar(20) NOT NULL,
                              lue boolean NOT NULL DEFAULT false
) ENGINE=InnoDB;