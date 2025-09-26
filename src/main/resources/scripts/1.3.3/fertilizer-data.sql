-- Fertilizer Type Data
INSERT INTO fertilizer_type(id, name)
VALUES
    (1,'Engrais Minéral' ),
    (2, 'Engrais Organique'),
    (3, 'Amendement Organique'),
    (4, 'Engrais Folière');

-- Fertilizer data
INSERT INTO fertilizer(id, name, unit, fertilizer_type_id) VALUES (nextval('fertilizer_id'), 'URÉE', 'T', 1);
INSERT INTO fertilizer(id, name, unit, fertilizer_type_id) VALUES (nextval('fertilizer_id'), 'NPK', 'T', 1);
INSERT INTO fertilizer(id, name, unit, fertilizer_type_id) VALUES (nextval('fertilizer_id'), 'DAP', 'T', 1);
INSERT INTO fertilizer(id, name, unit, fertilizer_type_id) VALUES (nextval('fertilizer_id'), 'MAP', 'T', 1);
INSERT INTO fertilizer(id, name, unit, fertilizer_type_id) VALUES (nextval('fertilizer_id'), 'Engrais Vert', 'T', 2);
INSERT INTO fertilizer(id, name, unit, fertilizer_type_id) VALUES (nextval('fertilizer_id'), 'Amendement Organique', 'T', 3);
INSERT INTO fertilizer(id, name, unit, fertilizer_type_id) VALUES (nextval('fertilizer_id'), 'Engrais Foliaire', 'L', 4);
