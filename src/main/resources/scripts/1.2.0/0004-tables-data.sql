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

-- Create city
INSERT INTO city(city_id, name, department_id) VALUES (1, 'NGOR', 1);
INSERT INTO city(city_id, name, department_id) VALUES (2, 'BISCUITERIE', 1);
INSERT INTO city(city_id, name, department_id) VALUES (3, 'CA.MERMOZ/ SACRE -COEUR', 1);
INSERT INTO city(city_id, name, department_id) VALUES (4, 'CAMBERENE', 1);
INSERT INTO city(city_id, name, department_id) VALUES (5, 'COLOBANE/FASS/GUEULE TAPEE', 1);

-- Fertilizer data
INSERT INTO fertilizer(id, name, type, unit) VALUES (1, 'UREA', 101, 'kg');
INSERT INTO fertilizer(id, name, type, unit) VALUES (2, 'NPK', 102, 'kg');
INSERT INTO fertilizer(id, name, type, unit) VALUES (3, 'DAP', 103, 'kg');
INSERT INTO fertilizer(id, name, type, unit) VALUES (4, 'MAP', 104, 'kg');
INSERT INTO fertilizer(id, name, type, unit) VALUES (5, 'GREEN_FERTILIZER', 202, 'T');
INSERT INTO fertilizer(id, name, type, unit) VALUES (6, 'ORGANIC_AMENDMENT', 202, 'T');
INSERT INTO fertilizer(id, name, type, unit) VALUES (7, 'FOLIAR_FERTILIZER', 203, 'L');

-- crop data
INSERT INTO crop(id, name, type) VALUES (1, 'POTATO', 100);
INSERT INTO crop(id, name, type) VALUES (2, 'OINION', 101);
INSERT INTO crop(id, name, type) VALUES (3, 'SWEET_POTATO', 102);
INSERT INTO crop(id, name, type) VALUES (4, 'CAROT', 103);
INSERT INTO crop(id, name, type) VALUES (5, 'CASSAVA', 104);
INSERT INTO crop(id, name, type) VALUES (6, 'BANANA', 105);
INSERT INTO crop(id, name, type) VALUES (7, 'TOMATO', 106);
INSERT INTO crop(id, name, type) VALUES (8, 'PEPPER', 107);
INSERT INTO crop(id, name, type) VALUES (9, 'BITTER_EGGPLANT', 108);
INSERT INTO crop(id, name, type) VALUES (10, 'SWEET_EGGPLANT', 109);
INSERT INTO crop(id, name, type) VALUES (11, 'BELL_PEPPER', 110);
INSERT INTO crop(id, name, type) VALUES (12, 'ZUCCHINI', 111);
INSERT INTO crop(id, name, type) VALUES (13, 'CUCUMBER', 112);
INSERT INTO crop(id, name, type) VALUES (14, 'CABBAGE', 113);
INSERT INTO crop(id, name, type) VALUES (15, 'STRAWBERRY', 114);
INSERT INTO crop(id, name, type) VALUES (16, 'OKRA', 115);
