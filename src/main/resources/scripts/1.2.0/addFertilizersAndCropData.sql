-- Create region
INSERT INTO region(region_id, name) VALUES (1, 'DAKAR');
INSERT INTO region(region_id, name) VALUES (2, 'DIOURBEL');
INSERT INTO region(region_id, name) VALUES (3, 'FATICK');
INSERT INTO region(region_id, name) VALUES (4, 'KAFFRINE');
INSERT INTO region(region_id, name) VALUES (5, 'KAOLACK');
INSERT INTO region(region_id, name) VALUES (6, 'KEDOUGOU');
INSERT INTO region(region_id, name) VALUES (7, 'LOUGA');
INSERT INTO region(region_id, name) VALUES (8, 'MATAM');
INSERT INTO region(region_id, name) VALUES (9, 'SAINT LOUIS');
INSERT INTO region(region_id, name) VALUES (10, 'TAMBACOUNDA');
INSERT INTO region(region_id, name) VALUES (11, 'THIÈS');
INSERT INTO region(region_id, name) VALUES (12, 'ZIGUINCHOR');
INSERT INTO region(region_id, name) VALUES (13, 'KOLDA');
INSERT INTO region(region_id, name) VALUES (14, 'SEDHIOU');

-- Create department Dakar region
INSERT INTO department(department_id, name, region_id) VALUES (1, 'DAKAR', 1);
INSERT INTO department(department_id, name, region_id) VALUES (2, 'PIKINE', 1);
INSERT INTO department(department_id, name, region_id) VALUES (3, 'RUFISQUE', 1);
INSERT INTO department(department_id, name, region_id) VALUES (4, 'GUÉDIAWAYE', 1);
INSERT INTO department(department_id, name, region_id) VALUES (5, 'KEUR MASSAR', 1);

-- Create municipality Dakar department
INSERT INTO municipality(municipality_id, name, department_id) VALUES (1, 'GOREE', 1);
INSERT INTO municipality(municipality_id, name, department_id) VALUES (2, 'DAKAR-PLATEAU', 1);
INSERT INTO municipality(municipality_id, name, department_id) VALUES (3, 'MÉDINA', 1);
INSERT INTO municipality(municipality_id, name, department_id) VALUES (4, 'GUEULE TAPÉE - FASS - COLOBANE', 1);
INSERT INTO municipality(municipality_id, name, department_id) VALUES (5, 'FANN/POINT E/ AMITIÉ', 1);
INSERT INTO municipality(municipality_id, name, department_id) VALUES (6, 'GRAND DAKAR', 1);
INSERT INTO municipality(municipality_id, name, department_id) VALUES (7, 'BISCUITERIE', 1);
INSERT INTO municipality(municipality_id, name, department_id) VALUES (8, 'HLM', 1);
INSERT INTO municipality(municipality_id, name, department_id) VALUES (9, 'HANN/ BEL AIR', 1);
INSERT INTO municipality(municipality_id, name, department_id) VALUES (10, 'SICAP LIBERTE', 1);
INSERT INTO municipality(municipality_id, name, department_id) VALUES (11, 'DIEUPPEUL DERKLE', 1);
INSERT INTO municipality(municipality_id, name, department_id) VALUES (12, 'OUAKAM', 1);
INSERT INTO municipality(municipality_id, name, department_id) VALUES (13, 'N''GOR', 1);
INSERT INTO municipality(municipality_id, name, department_id) VALUES (14, 'YOFF', 1);
INSERT INTO municipality(municipality_id, name, department_id) VALUES (15, 'MERMOZ/ SACRÉ-COEUR', 1);
INSERT INTO municipality(municipality_id, name, department_id) VALUES (16, 'GRAND YOFF', 1);
INSERT INTO municipality(municipality_id, name, department_id) VALUES (17, 'PATTE-D''OIE', 1);
INSERT INTO municipality(municipality_id, name, department_id) VALUES (18, 'PARCELLES ASSAINIES', 1);
INSERT INTO municipality(municipality_id, name, department_id) VALUES (19, 'CAMBERENE', 1);

-- PIKINE Department
INSERT INTO municipality(municipality_id, name, department_id) VALUES (20, 'PIKINE OUEST', 2);
INSERT INTO municipality(municipality_id, name, department_id) VALUES (21, 'PIKINE EST', 2);
INSERT INTO municipality(municipality_id, name, department_id) VALUES (22, 'PIKINE SUD', 2);
INSERT INTO municipality(municipality_id, name, department_id) VALUES (23, 'DALIFORD', 2);
INSERT INTO municipality(municipality_id, name, department_id) VALUES (24, 'DJIDAH THIAROYE KAO', 2);
INSERT INTO municipality(municipality_id, name, department_id) VALUES (25, 'GUINAW RAIL NORD', 2);
INSERT INTO municipality(municipality_id, name, department_id) VALUES (26, 'GUINAW RAIL SUD', 2);
INSERT INTO municipality(municipality_id, name, department_id) VALUES (27, 'THIAROYE /MER', 2);
INSERT INTO municipality(municipality_id, name, department_id) VALUES (28, 'DIACK SAO', 2);
INSERT INTO municipality(municipality_id, name, department_id) VALUES (29, 'DIAMAGUENE/SICAP M''BAO', 2);
INSERT INTO municipality(municipality_id, name, department_id) VALUES (30, 'THIAROYE GARE', 2);
INSERT INTO municipality(municipality_id, name, department_id) VALUES (31, 'M''BAO', 2);

-- RUFISQUE Department
INSERT INTO municipality(municipality_id, name, department_id) VALUES (32, 'RUFISQUE NORD', 3);
INSERT INTO municipality(municipality_id, name, department_id) VALUES (33, 'RUFISQUE EST', 3);
INSERT INTO municipality(municipality_id, name, department_id) VALUES (34, 'RUFISQUE OUEST', 3);
INSERT INTO municipality(municipality_id, name, department_id) VALUES (35, 'BARGNY', 3);
INSERT INTO municipality(municipality_id, name, department_id) VALUES (36, 'SENDOU', 3);
INSERT INTO municipality(municipality_id, name, department_id) VALUES (37, 'YENE', 3);
INSERT INTO municipality(municipality_id, name, department_id) VALUES (38, 'DIAMNIADIO', 3);
INSERT INTO municipality(municipality_id, name, department_id) VALUES (39, 'SEBIKOTANE', 3);
INSERT INTO municipality(municipality_id, name, department_id) VALUES (40, 'BAMBYLOR', 3);
INSERT INTO municipality(municipality_id, name, department_id) VALUES (41, 'TIVAOUANE PEULHNIAGHA', 3);
INSERT INTO municipality(municipality_id, name, department_id) VALUES (42, 'SANGALKAM', 3);

-- GUÉDIAWAYE Department
INSERT INTO municipality(municipality_id, name, department_id) VALUES (43, 'GOLF SUD', 4);
INSERT INTO municipality(municipality_id, name, department_id) VALUES (44, 'SAM NOTAIRE', 4);
INSERT INTO municipality(municipality_id, name, department_id) VALUES (45, 'N''DIAREME LIMAMOULAYE', 4);
INSERT INTO municipality(municipality_id, name, department_id) VALUES (46, 'WAKHINANE NIMZATT', 4);
INSERT INTO municipality(municipality_id, name, department_id) VALUES (47, 'MEDINA GOUNASS', 4);

-- KEUR MASSAR Department
INSERT INTO municipality(municipality_id, name, department_id) VALUES (48, 'YEUMBEUL NORD', 5);
INSERT INTO municipality(municipality_id, name, department_id) VALUES (49, 'YEUMBEUL SUD', 5);
INSERT INTO municipality(municipality_id, name, department_id) VALUES (50, 'MALIKA', 5);
INSERT INTO municipality(municipality_id, name, department_id) VALUES (51, 'KEUR MASSAR NORD', 5);
INSERT INTO municipality(municipality_id, name, department_id) VALUES (52, 'JAXAAY-PARCELLES', 5);
INSERT INTO municipality(municipality_id, name, department_id) VALUES (53, 'KEUR MASSAR SUD', 5);

-- Create department DIOURBEL region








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