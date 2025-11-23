-- Fertilizer Type Data
INSERT INTO fertilizer_type(id, name)
VALUES
    (1,'Engrais Minéraux' ),
    (2, 'Engrais Organiques Solides'),
    (3, 'Amendements Organiques'),
    (4, 'Engrais Foliaires');

-- Fertilizer data
INSERT INTO fertilizer(id, name, unit, fertilizer_type_id) VALUES (nextval('fertilizer_id'), 'NPK 10-10-20', 'T', 1);
INSERT INTO fertilizer(id, name, unit, fertilizer_type_id) VALUES (nextval('fertilizer_id'), 'NPK 9-23-30', 'T', 1);
INSERT INTO fertilizer(id, name, unit, fertilizer_type_id) VALUES (nextval('fertilizer_id'), 'URÉE', 'T', 1);
INSERT INTO fertilizer(id, name, unit, fertilizer_type_id) VALUES (nextval('fertilizer_id'), 'Engrais Organiques Solides', 'T', 2);
INSERT INTO fertilizer(id, name, unit, fertilizer_type_id) VALUES (nextval('fertilizer_id'), 'Amendement Organique', 'T', 3);
INSERT INTO fertilizer(id, name, unit, fertilizer_type_id) VALUES (nextval('fertilizer_id'), 'Engrais Foliaire', 'L', 4);


-- crop data
INSERT INTO crop(id, name) VALUES (nextval('crop_id'), 'Patate');
INSERT INTO crop(id, name) VALUES (nextval('crop_id'), 'OIGNON');
INSERT INTO crop(id, name) VALUES (nextval('crop_id'), 'Patate douce');
INSERT INTO crop(id, name) VALUES (nextval('crop_id'), 'Carotte');
INSERT INTO crop(id, name) VALUES (nextval('crop_id'), 'Manioc');
INSERT INTO crop(id, name) VALUES (nextval('crop_id'), 'Banane');
INSERT INTO crop(id, name) VALUES (nextval('crop_id'), 'Tomate');
INSERT INTO crop(id, name) VALUES (nextval('crop_id'), 'Piment');
INSERT INTO crop(id, name) VALUES (nextval('crop_id'), 'Aubergine Amère');
INSERT INTO crop(id, name) VALUES (nextval('crop_id'), 'Aubergine Douce');
INSERT INTO crop(id, name) VALUES (nextval('crop_id'), 'Poivron');
INSERT INTO crop(id, name) VALUES (nextval('crop_id'), 'Courgette');
INSERT INTO crop(id, name) VALUES (nextval('crop_id'), 'Concombre');
INSERT INTO crop(id, name) VALUES (nextval('crop_id'), 'Chou');
INSERT INTO crop(id, name) VALUES (nextval('crop_id'), 'Fraise');
INSERT INTO crop(id, name) VALUES (nextval('crop_id'), 'Gombo');