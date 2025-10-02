-- Create Country
INSERT INTO country(country_id, code, name) VALUES (1, 'SEN', 'Sénégal');

-- Create region
INSERT INTO region(region_id, name, country_id) VALUES (1, 'DAKAR', 1);
INSERT INTO region(region_id, name, country_id) VALUES (2, 'ZIGUINCHOR', 1);
INSERT INTO region(region_id, name, country_id) VALUES (3, 'DIOURBEL', 1);
INSERT INTO region(region_id, name, country_id) VALUES (4, 'SAINT LOUIS', 1);
INSERT INTO region(region_id, name, country_id) VALUES (5, 'TAMBACOUNDA', 1);
INSERT INTO region(region_id, name, country_id) VALUES (6, 'KAOLACK', 1);
INSERT INTO region(region_id, name, country_id) VALUES (7, 'THIES', 1);
INSERT INTO region(region_id, name, country_id) VALUES (8, 'LOUGA', 1);
INSERT INTO region(region_id, name, country_id) VALUES (9, 'FATICK', 1);
INSERT INTO region(region_id, name, country_id) VALUES (10, 'KOLDA', 1);
INSERT INTO region(region_id, name, country_id) VALUES (11, 'MATAM', 1);
INSERT INTO region(region_id, name, country_id) VALUES (12, 'KAFFRINE', 1);
INSERT INTO region(region_id, name, country_id) VALUES (13, 'KEDOUGOU', 1);
INSERT INTO region(region_id, name, country_id) VALUES (14, 'SEDHIOU', 1);

-- Create department
INSERT INTO department(department_id, name, region_id) VALUES (1, 'DAKAR', 1);
INSERT INTO department(department_id, name, region_id) VALUES (2, 'BIGNONA', 2);

-- Create municipality
INSERT INTO municipality(municipality_id, name, department_id) VALUES (1, 'NGOR', 1);
INSERT INTO municipality(municipality_id, name, department_id) VALUES (2, 'BISCUITERIE', 1);
INSERT INTO municipality(municipality_id, name, department_id) VALUES (3, 'CA.MERMOZ/ SACRE - COEUR', 1);
INSERT INTO municipality(municipality_id, name, department_id) VALUES (4, 'CAMBERENE', 1);
INSERT INTO municipality(municipality_id, name, department_id) VALUES (5, 'COLOBANE/FASS/GUEULE TAPEE', 1);

-- Create district
INSERT INTO district(district_id, name, municipality_id) VALUES (1, 'NGOR', 1);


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