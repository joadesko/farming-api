select nextval('fertilizer_id');
select nextval('crop_id');
-- Empty crop table
DELETE FROM crop;
-- Empty fertilizer table
DELETE FROM fertilizer;
-- ALTER SEQUENCE
ALTER SEQUENCE crop_id restart with 1;
ALTER SEQUENCE fertilizer_id restart with 1;
---

-- Fertilizer data
INSERT INTO fertilizer(id, name, type, unit) VALUES (nextval('fertilizer_id'), 'URÉE', 101, 'kg');
INSERT INTO fertilizer(id, name, type, unit) VALUES (nextval('fertilizer_id'), 'NPK', 102, 'kg');
INSERT INTO fertilizer(id, name, type, unit) VALUES (nextval('fertilizer_id'), 'DAP', 103, 'kg');
INSERT INTO fertilizer(id, name, type, unit) VALUES (nextval('fertilizer_id'), 'MAP', 104, 'kg');
INSERT INTO fertilizer(id, name, type, unit) VALUES (nextval('fertilizer_id'), 'Engrais Vert', 202, 'T');
INSERT INTO fertilizer(id, name, type, unit) VALUES (nextval('fertilizer_id'), 'Amendement Organique', 202, 'T');
INSERT INTO fertilizer(id, name, type, unit) VALUES (nextval('fertilizer_id'), 'Engrais Foliaire', 203, 'L');

-- crop data
INSERT INTO crop(id, name, type) VALUES (nextval('crop_id'), 'Patate', 100);
INSERT INTO crop(id, name, type) VALUES (nextval('crop_id'), 'OIGNON', 101);
INSERT INTO crop(id, name, type) VALUES (nextval('crop_id'), 'Patate douce', 102);
INSERT INTO crop(id, name, type) VALUES (nextval('crop_id'), 'Carotte', 103);
INSERT INTO crop(id, name, type) VALUES (nextval('crop_id'), 'Manioc', 104);
INSERT INTO crop(id, name, type) VALUES (nextval('crop_id'), 'Banane', 105);
INSERT INTO crop(id, name, type) VALUES (nextval('crop_id'), 'Tomate', 106);
INSERT INTO crop(id, name, type) VALUES (nextval('crop_id'), 'Piment', 107);
INSERT INTO crop(id, name, type) VALUES (nextval('crop_id'), 'Aubergine Amère', 108);
INSERT INTO crop(id, name, type) VALUES (nextval('crop_id'), 'Aubergine Douce', 109);
INSERT INTO crop(id, name, type) VALUES (nextval('crop_id'), 'Poivron', 110);
INSERT INTO crop(id, name, type) VALUES (nextval('crop_id'), 'Courgette', 111);
INSERT INTO crop(id, name, type) VALUES (nextval('crop_id'), 'Concombre', 112);
INSERT INTO crop(id, name, type) VALUES (nextval('crop_id'), 'Chou', 113);
INSERT INTO crop(id, name, type) VALUES (nextval('crop_id'), 'Fraise', 114);
INSERT INTO crop(id, name, type) VALUES (nextval('crop_id'), 'Gombo', 115);