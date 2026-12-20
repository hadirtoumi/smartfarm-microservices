INSERT INTO parcelle (id, nom, superficie, localisation, type_sol) VALUES
                                                                       (1, 'Parcelle Nord', 12.5, 'Sousse', 'Argileux'),
                                                                       (2, 'Parcelle Sud', 8.0, 'Monastir', 'Sableux'),
                                                                       (3, 'Verger Est', 5.2, 'Mahdia', 'Limoneux');

INSERT INTO culture (id, nom, date_semis, date_recolte_prevue, parcelle_id) VALUES
                                                                                (1, 'Blé', '2026-11-10', '2027-06-15', 1),
                                                                                (2, 'Tomate', '2026-12-01', '2027-04-20', 2),
                                                                                (3, 'Olivier', '2020-03-15', '2027-11-30', 3);