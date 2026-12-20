INSERT INTO capteur (id, reference, type, seuil_min, seuil_max, actif, parcelle_id) VALUES
                                                                                        (1, 'HUM-001', 'HUMIDITE', 30, 80, true, 1),
                                                                                        (2, 'TEMP-001', 'TEMPERATURE', 5, 35, true, 2),
                                                                                        (3, 'PH-001', 'PH', 5.5, 7.5, true, 3);

INSERT INTO mesure (id, valeur, date_mesure, capteur_id) VALUES
                                                             (1, 55.0, '2026-12-18 08:00:00', 1),
                                                             (2, 22.5, '2026-12-18 08:00:00', 2),
                                                             (3, 6.8, '2026-12-18 08:00:00', 3);