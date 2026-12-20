CREATE TABLE parcelle (
                          id int AUTO_INCREMENT PRIMARY KEY,
                          nom varchar(100) NOT NULL,
                          superficie double NOT NULL,
                          localisation varchar(255) DEFAULT NULL,
                          type_sol varchar(100) DEFAULT NULL
) ENGINE=InnoDB;