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
INSERT INTO department(department_id, name, region_id) VALUES (6, 'BAMBEY', 2);
INSERT INTO department(department_id, name, region_id) VALUES (7, 'DIOURBEL', 2);
INSERT INTO department(department_id, name, region_id) VALUES (8, 'MBACKE', 2);

-- Create municipality BAMBEY department
INSERT INTO municipality(municipality_id, name, department_id) VALUES (54, 'BAMBEY', 6);
INSERT INTO municipality(municipality_id, name, department_id) VALUES (55, 'BABA GARAGE', 6);
INSERT INTO municipality(municipality_id, name, department_id) VALUES (55, 'DINGUIRAYE', 6);
INSERT INTO municipality(municipality_id, name, department_id) VALUES (56, 'KEUR SAMBA KANE', 6);
INSERT INTO municipality(municipality_id, name, department_id) VALUES (57, 'GAWANE', 6);
INSERT INTO municipality(municipality_id, name, department_id) VALUES (58, 'LAMBAYE', 6);
INSERT INTO municipality(municipality_id, name, department_id) VALUES (59, 'N''GOGOM ', 6);
INSERT INTO municipality(municipality_id, name, department_id) VALUES (60, 'REFANE', 6);
INSERT INTO municipality(municipality_id, name, department_id) VALUES (61, 'DANGALMA', 6);
INSERT INTO municipality(municipality_id, name, department_id) VALUES (62, 'N''DONDOL ', 6);
INSERT INTO municipality(municipality_id, name, department_id) VALUES (63, 'N''GOYE', 6);
INSERT INTO municipality(municipality_id, name, department_id) VALUES (64, 'N''GOYE', 6);
INSERT INTO municipality(municipality_id, name, department_id) VALUES (65, 'THIAKAR', 6);

-- Create municipality DIOURBEL department
INSERT INTO municipality(municipality_id, name, department_id) VALUES (66, 'DIOURBEL', 7);
INSERT INTO municipality(municipality_id, name, department_id) VALUES (67, 'DANKH SENE', 7);
INSERT INTO municipality(municipality_id, name, department_id) VALUES (68, 'DANKH SENE', 7);
INSERT INTO municipality(municipality_id, name, department_id) VALUES (69, 'N''DINDY ', 7);
INSERT INTO municipality(municipality_id, name, department_id) VALUES (70, 'KEUR N''GALGOU', 7);
INSERT INTO municipality(municipality_id, name, department_id) VALUES (71, 'TAIBA MOUTOUPHA', 7);
INSERT INTO municipality(municipality_id, name, department_id) VALUES (72, 'TOUBA LAPPE', 7);
INSERT INTO municipality(municipality_id, name, department_id) VALUES (73, 'N''DOULO', 7);
INSERT INTO municipality(municipality_id, name, department_id) VALUES (74, 'N''GOHE', 7);
INSERT INTO municipality(municipality_id, name, department_id) VALUES (75, 'PATAR', 7);
INSERT INTO municipality(municipality_id, name, department_id) VALUES (76, 'TOCKY GARE', 7);
INSERT INTO municipality(municipality_id, name, department_id) VALUES (77, 'TOURE M''BONDE', 7);
-- Create municipality MBACKE department
INSERT INTO municipality(municipality_id, name, department_id) VALUES (78, 'M''BACKE', 8);
INSERT INTO municipality(municipality_id, name, department_id) VALUES (79, 'DENDEYE GOUYE GUI', 8);
INSERT INTO municipality(municipality_id, name, department_id) VALUES (80, 'DAROU SALAM TYP', 8);
INSERT INTO municipality(municipality_id, name, department_id) VALUES (81, 'KAEL', 8);
INSERT INTO municipality(municipality_id, name, department_id) VALUES (82, 'MADINA', 8);
INSERT INTO municipality(municipality_id, name, department_id) VALUES (83, 'N''DIOUMANE T. THIEKENE', 8);
INSERT INTO municipality(municipality_id, name, department_id) VALUES (84, 'TOUBA M''BOUL', 8);
INSERT INTO municipality(municipality_id, name, department_id) VALUES (85, 'DAROU NAHIM', 8);
INSERT INTO municipality(municipality_id, name, department_id) VALUES (86, 'TAIBA TIECKENE', 8);
INSERT INTO municipality(municipality_id, name, department_id) VALUES (87, 'DALLA N''GABOU', 8);
INSERT INTO municipality(municipality_id, name, department_id) VALUES (88, 'MISSIRAH', 8);
INSERT INTO municipality(municipality_id, name, department_id) VALUES (89, 'N''GHAYE', 8);
INSERT INTO municipality(municipality_id, name, department_id) VALUES (90, 'TOUBA FALL', 8);
INSERT INTO municipality(municipality_id, name, department_id) VALUES (91, 'TOUBA MOSQUEE', 8);
INSERT INTO municipality(municipality_id, name, department_id) VALUES (92, 'SADIO', 8);
INSERT INTO municipality(municipality_id, name, department_id) VALUES (93, 'TAÏF', 8);

-- Create department FATICK region
INSERT INTO department(department_id, name, region_id) VALUES (9, 'FATICK', 3);
INSERT INTO department(department_id, name, region_id) VALUES (10, 'FOUNDIOUGNE', 3);
INSERT INTO department(department_id, name, region_id) VALUES (11, 'GOSSAS', 3);

-- Create municipality FATICK department
INSERT INTO municipality(municipality_id, name, department_id) VALUES (94, 'FATICK', 9);
INSERT INTO municipality(municipality_id, name, department_id) VALUES (95, 'DIOFIOR', 9);
INSERT INTO municipality(municipality_id, name, department_id) VALUES (96, 'DIAOULE', 9);
INSERT INTO municipality(municipality_id, name, department_id) VALUES (97, 'MBELACADIAO', 9);
INSERT INTO municipality(municipality_id, name, department_id) VALUES (98, 'NDIOB', 9);
INSERT INTO municipality(municipality_id, name, department_id) VALUES (99, 'THIARE NDIALGUI', 9);
INSERT INTO municipality(municipality_id, name, department_id) VALUES (100, 'DIAKHAO', 9);
INSERT INTO municipality(municipality_id, name, department_id) VALUES (101, 'FIMELA', 9);
INSERT INTO municipality(municipality_id, name, department_id) VALUES (102, 'LOUL-SESSENE', 9);
INSERT INTO municipality(municipality_id, name, department_id) VALUES (103, 'PALMARIN FACAO', 9);
INSERT INTO municipality(municipality_id, name, department_id) VALUES (104, 'DJILASSE', 9);
INSERT INTO municipality(municipality_id, name, department_id) VALUES (105, 'NGAYOKHEME', 9);
INSERT INTO municipality(municipality_id, name, department_id) VALUES (106, 'NIAKHAR', 9);
INSERT INTO municipality(municipality_id, name, department_id) VALUES (107, 'PATAR', 9);
INSERT INTO municipality(municipality_id, name, department_id) VALUES (108, 'DIARERE', 9);
INSERT INTO municipality(municipality_id, name, department_id) VALUES (109, 'DIOUROUP', 9);
INSERT INTO municipality(municipality_id, name, department_id) VALUES (110, 'TATTAGUINE', 9);

-- Create municipality FOUNDIOUGNE department
INSERT INTO municipality(municipality_id, name, department_id) VALUES (111, 'FOUNDIOUGNE', 10);
INSERT INTO municipality(municipality_id, name, department_id) VALUES (112, 'SOKONE', 10);
INSERT INTO municipality(municipality_id, name, department_id) VALUES (113, 'DJILOR', 10);
INSERT INTO municipality(municipality_id, name, department_id) VALUES (114, 'DIOSSONG', 10);
INSERT INTO municipality(municipality_id, name, department_id) VALUES (115, 'DIAGANE BARKA', 10);
INSERT INTO municipality(municipality_id, name, department_id) VALUES (116, 'MBAM', 10);
INSERT INTO municipality(municipality_id, name, department_id) VALUES (117, 'NIASSENE', 10);
INSERT INTO municipality(municipality_id, name, department_id) VALUES (118, 'PASSY', 10);
INSERT INTO municipality(municipality_id, name, department_id) VALUES (119, 'SOUM', 10);
INSERT INTO municipality(municipality_id, name, department_id) VALUES (120, 'BASSOUL', 10);
INSERT INTO municipality(municipality_id, name, department_id) VALUES (121, 'DIONEWAR', 10);
INSERT INTO municipality(municipality_id, name, department_id) VALUES (122, 'DJIRNDA', 10);
INSERT INTO municipality(municipality_id, name, department_id) VALUES (123, 'KEUR SALOUM DIANE', 10);
INSERT INTO municipality(municipality_id, name, department_id) VALUES (124, 'KEUR SAMBA GUEYE', 10);
INSERT INTO municipality(municipality_id, name, department_id) VALUES (125, 'NIORO ALASSANE', 10);
INSERT INTO municipality(municipality_id, name, department_id) VALUES (126, 'TALL', 10);
INSERT INTO municipality(municipality_id, name, department_id) VALUES (127, 'TOUBACOUTA', 10);
INSERT INTO municipality(municipality_id, name, department_id) VALUES (128, 'KARANG POSTE', 10);

-- Create municipality GOSSAS department
INSERT INTO municipality(municipality_id, name, department_id) VALUES (129, 'GOSSAS', 11);
INSERT INTO municipality(municipality_id, name, department_id) VALUES (130, 'COLOBANE', 11);
INSERT INTO municipality(municipality_id, name, department_id) VALUES (131, 'MBAR', 11);
INSERT INTO municipality(municipality_id, name, department_id) VALUES (132, 'NDIENE LAGANE', 11);
INSERT INTO municipality(municipality_id, name, department_id) VALUES (133, 'OUADIOUR', 11);
INSERT INTO municipality(municipality_id, name, department_id) VALUES (134, 'PATAR LIA', 11);

-- Create department KAFFRINE region
INSERT INTO department(department_id, name, region_id) VALUES (12, 'KAFFRINE', 4);
INSERT INTO department(department_id, name, region_id) VALUES (13, 'BIRKELANE', 4);
INSERT INTO department(department_id, name, region_id) VALUES (14, 'KOUNGHEUL', 4);
INSERT INTO department(department_id, name, region_id) VALUES (15, 'MALEM HODDAR', 4);

-- Create municipality for KAFFRINE department
INSERT INTO municipality(municipality_id, name, department_id) VALUES (135, 'KAFFRINE', 12);
INSERT INTO municipality(municipality_id, name, department_id) VALUES (136, 'BOULEL', 12);
INSERT INTO municipality(municipality_id, name, department_id) VALUES (137, 'GNIBY', 12);
INSERT INTO municipality(municipality_id, name, department_id) VALUES (138, 'KAHI', 12);
INSERT INTO municipality(municipality_id, name, department_id) VALUES (139, 'DIOKOUL M’BELBOUCK', 12);
INSERT INTO municipality(municipality_id, name, department_id) VALUES (140, 'KATHIOTE', 12);
INSERT INTO municipality(municipality_id, name, department_id) VALUES (141, 'MEDINATOUL SALAM 2', 12);
INSERT INTO municipality(municipality_id, name, department_id) VALUES (142, 'DIAMAGADIO', 12);
INSERT INTO municipality(municipality_id, name, department_id) VALUES (143, 'N''GANDA', 12);

-- Create municipality for BIRKELANE department
INSERT INTO municipality(municipality_id, name, department_id) VALUES (144, 'BIRKELANE', 13);
INSERT INTO municipality(municipality_id, name, department_id) VALUES (145, 'KEUR M''BOUKI', 13);
INSERT INTO municipality(municipality_id, name, department_id) VALUES (146, 'TOUBA M''BELLA', 13);
INSERT INTO municipality(municipality_id, name, department_id) VALUES (147, 'DIAMAL', 13);
INSERT INTO municipality(municipality_id, name, department_id) VALUES (148, 'MABO', 13);
INSERT INTO municipality(municipality_id, name, department_id) VALUES (149, 'N''DIOGNICK', 13);
INSERT INTO municipality(municipality_id, name, department_id) VALUES (150, 'MBEULEUP', 13);
INSERT INTO municipality(municipality_id, name, department_id) VALUES (151, 'SEGRE GATTA', 13);

-- Create municipality for KOUNGHEUL department
INSERT INTO municipality(municipality_id, name, department_id) VALUES (152, 'KOUNGHEUL', 14);
INSERT INTO municipality(municipality_id, name, department_id) VALUES (153, 'SALY ESCALE', 14);
INSERT INTO municipality(municipality_id, name, department_id) VALUES (154, 'FASS THIEKENE', 14);
INSERT INTO municipality(municipality_id, name, department_id) VALUES (155, 'IDA MOURIDE', 14);
INSERT INTO municipality(municipality_id, name, department_id) VALUES (156, 'LOUR ESCALE', 14);
INSERT INTO municipality(municipality_id, name, department_id) VALUES (157, 'RIBOT ESCALE', 14);
INSERT INTO municipality(municipality_id, name, department_id) VALUES (158, 'GAINTHE PATHE', 14);
INSERT INTO municipality(municipality_id, name, department_id) VALUES (159, 'MAKA YOP', 14);
INSERT INTO municipality(municipality_id, name, department_id) VALUES (160, 'MISSIRAH WADENE', 14);

-- Create municipality for MALEM HODDAR department
INSERT INTO municipality(municipality_id, name, department_id) VALUES (161, 'MALEM HODDAR', 15);
INSERT INTO municipality(municipality_id, name, department_id) VALUES (162, 'DAROU MINAM II', 15);
INSERT INTO municipality(municipality_id, name, department_id) VALUES (163, 'N''DIOUM N''GAINTH', 15);
INSERT INTO municipality(municipality_id, name, department_id) VALUES (164, 'KHELCOM', 15);
INSERT INTO municipality(municipality_id, name, department_id) VALUES (165, 'NDIOBENE SAMBA LAMO', 15);
INSERT INTO municipality(municipality_id, name, department_id) VALUES (166, 'DIANKE SOUF', 15);
INSERT INTO municipality(municipality_id, name, department_id) VALUES (167, 'SAGNA', 15);

-- Create department KAOLACK region
INSERT INTO department(department_id, name, region_id) VALUES (16, 'KAOLACK', 5);
INSERT INTO department(department_id, name, region_id) VALUES (17, 'NIORO', 5);
INSERT INTO department(department_id, name, region_id) VALUES (18, 'GUINGUINEO', 5);

-- Create municipality for KAOLACK department
INSERT INTO municipality(municipality_id, name, department_id) VALUES (168, 'KAOLACK', 16);
INSERT INTO municipality(municipality_id, name, department_id) VALUES (169, 'KAHONE', 16);
INSERT INTO municipality(municipality_id, name, department_id) VALUES (170, 'KEUR SOCE', 16);
INSERT INTO municipality(municipality_id, name, department_id) VALUES (171, 'NDIAFFATE', 16);
INSERT INTO municipality(municipality_id, name, department_id) VALUES (172, 'NDIEDIENG', 16);
INSERT INTO municipality(municipality_id, name, department_id) VALUES (173, 'LATMINGUE', 16);
INSERT INTO municipality(municipality_id, name, department_id) VALUES (174, 'THIARE', 16);
INSERT INTO municipality(municipality_id, name, department_id) VALUES (175, 'KEUR BAKA', 16);
INSERT INTO municipality(municipality_id, name, department_id) VALUES (176, 'NDOFFANE', 16);
INSERT INTO municipality(municipality_id, name, department_id) VALUES (177, 'DYA', 16);
INSERT INTO municipality(municipality_id, name, department_id) VALUES (178, 'NDIEBEL', 16);
INSERT INTO municipality(municipality_id, name, department_id) VALUES (179, 'THIOMBY', 16);
INSERT INTO municipality(municipality_id, name, department_id) VALUES (180, 'GANDIAYE', 16);
INSERT INTO municipality(municipality_id, name, department_id) VALUES (181, 'SIBASSOR', 16);

-- create municipality for NIORO department
INSERT INTO municipality(municipality_id, name, department_id) VALUES (182, 'NIORO DU RIP', 17);
INSERT INTO municipality(municipality_id, name, department_id) VALUES (183, 'KAYEMOR', 17);
INSERT INTO municipality(municipality_id, name, department_id) VALUES (184, 'MEDINA-SABAKH', 17);
INSERT INTO municipality(municipality_id, name, department_id) VALUES (185, 'NGAYENE', 17);
INSERT INTO municipality(municipality_id, name, department_id) VALUES (186, 'GAINTE KAYE', 17);
INSERT INTO municipality(municipality_id, name, department_id) VALUES (187, 'PAOSKOTO', 17);
INSERT INTO municipality(municipality_id, name, department_id) VALUES (187, 'POROKHANE', 17);
INSERT INTO municipality(municipality_id, name, department_id) VALUES (189, 'TAÏBA NIASSENE', 17);
INSERT INTO municipality(municipality_id, name, department_id) VALUES (190, 'DABALY', 17);
INSERT INTO municipality(municipality_id, name, department_id) VALUES (191, 'DAROU SALAM', 17);
INSERT INTO municipality(municipality_id, name, department_id) VALUES (192, 'KEUR MABA DIAKHOU', 17);
INSERT INTO municipality(municipality_id, name, department_id) VALUES (193, 'NDRAME ESCALE', 17);
INSERT INTO municipality(municipality_id, name, department_id) VALUES (194, 'WACK NGOUNA', 17);
INSERT INTO municipality(municipality_id, name, department_id) VALUES (195, 'KEUR MANDONGO', 17);
INSERT INTO municipality(municipality_id, name, department_id) VALUES (196, 'KEUR MADIABEL', 17);

-- create municipality for GUINGUINEO department
INSERT INTO municipality(municipality_id, name, department_id) VALUES (197, 'GUINGUINEO', 18);
INSERT INTO municipality(municipality_id, name, department_id) VALUES (198, 'MBADAKHOUNE', 18);
INSERT INTO municipality(municipality_id, name, department_id) VALUES (199, 'NDIAGO', 18);
INSERT INTO municipality(municipality_id, name, department_id) VALUES (200, 'NGATHIE NAOUDE', 18);
INSERT INTO municipality(municipality_id, name, department_id) VALUES (201, 'KHELCOM BIRAME', 18);
INSERT INTO municipality(municipality_id, name, department_id) VALUES (202, 'FASS', 18);
INSERT INTO municipality(municipality_id, name, department_id) VALUES (203, 'GAGNICK', 18);
INSERT INTO municipality(municipality_id, name, department_id) VALUES (204, 'NGUELOU', 18);
INSERT INTO municipality(municipality_id, name, department_id) VALUES (205, 'OUROUR', 18);
INSERT INTO municipality(municipality_id, name, department_id) VALUES (206, 'DARA MBOSS', 18);
INSERT INTO municipality(municipality_id, name, department_id) VALUES (207, 'PANAL OUOLOF', 18);
INSERT INTO municipality(municipality_id, name, department_id) VALUES (208, 'MBOSS', 18);

-- Create department KEDOUGOU region
INSERT INTO department(department_id, name, region_id) VALUES (19, 'KEDOUGOU', 6);
INSERT INTO department(department_id, name, region_id) VALUES (20, 'SALEMATA', 6);
INSERT INTO department(department_id, name, region_id) VALUES (21, 'SARAYA', 6);

-- create municipality for KEDOUGOU department
INSERT INTO municipality(municipality_id, name, department_id) VALUES (209, 'KEDOUGOU', 19);
INSERT INTO municipality(municipality_id, name, department_id) VALUES (210, 'BANDAFASSI', 19);
INSERT INTO municipality(municipality_id, name, department_id) VALUES (211, 'TOMBORONKOTO', 19);
INSERT INTO municipality(municipality_id, name, department_id) VALUES (212, 'DINDIFELO', 19);
INSERT INTO municipality(municipality_id, name, department_id) VALUES (213, 'NINEFECHA', 19);
INSERT INTO municipality(municipality_id, name, department_id) VALUES (214, 'DIMBOLI', 19);
INSERT INTO municipality(municipality_id, name, department_id) VALUES (215, 'FONGOLEMBI', 19);

-- create municipality for SALEMATA department
INSERT INTO municipality(municipality_id, name, department_id) VALUES (216, 'SALEMATA', 20);
INSERT INTO municipality(municipality_id, name, department_id) VALUES (217, 'DAKATELI', 20);
INSERT INTO municipality(municipality_id, name, department_id) VALUES (218, 'KEVOYE', 20);
INSERT INTO municipality(municipality_id, name, department_id) VALUES (219, 'DAR SALAM', 20);
INSERT INTO municipality(municipality_id, name, department_id) VALUES (220, 'ETHIOLO', 20);
INSERT INTO municipality(municipality_id, name, department_id) VALUES (221, 'OUBADJI', 20);

-- create municipality for SARAYA department
INSERT INTO municipality(municipality_id, name, department_id) VALUES (222, 'SARAYA', 21);
INSERT INTO municipality(municipality_id, name, department_id) VALUES (223, 'MEDINA BAFFE', 21);
INSERT INTO municipality(municipality_id, name, department_id) VALUES (224, 'BEMBOU', 21);
INSERT INTO municipality(municipality_id, name, department_id) VALUES (225, 'KHOSSANTO', 21);
INSERT INTO municipality(municipality_id, name, department_id) VALUES (226, 'MISSIRAH SIRIMANA', 21);
INSERT INTO municipality(municipality_id, name, department_id) VALUES (227, 'SABODALA', 21);

-- Create department LOUGA region
INSERT INTO department(department_id, name, region_id) VALUES (22, 'KEBEMER', 7);
INSERT INTO department(department_id, name, region_id) VALUES (23, 'LINGUERE', 7);
INSERT INTO department(department_id, name, region_id) VALUES (24, 'LOUGA', 7);

-- create municipality for KEBEMER department
INSERT INTO municipality(municipality_id, name, department_id) VALUES (228, 'KEBEMER', 22);
INSERT INTO municipality(municipality_id, name, department_id) VALUES (229, 'DAROU MARNANE', 22);
INSERT INTO municipality(municipality_id, name, department_id) VALUES (230, 'DAROU MOUSTY', 22);
INSERT INTO municipality(municipality_id, name, department_id) VALUES (231, 'MBADIANE', 22);
INSERT INTO municipality(municipality_id, name, department_id) VALUES (232, 'NDOYENE', 22);
INSERT INTO municipality(municipality_id, name, department_id) VALUES (233, 'SAM YABAL', 22);
INSERT INTO municipality(municipality_id, name, department_id) VALUES (234, 'TOUBA MERINA', 22);
INSERT INTO municipality(municipality_id, name, department_id) VALUES (235, 'MBACKE CADIOR', 22);
INSERT INTO municipality(municipality_id, name, department_id) VALUES (236, 'BADEGNE OUOLOF', 22);
INSERT INTO municipality(municipality_id, name, department_id) VALUES (237, 'DIOKOUL DIAWRIGNE', 22);
INSERT INTO municipality(municipality_id, name, department_id) VALUES (238, 'KAB GAYE', 22);
INSERT INTO municipality(municipality_id, name, department_id) VALUES (239, 'NDANDE', 22);
INSERT INTO municipality(municipality_id, name, department_id) VALUES (242, 'THIEPPE', 22);
INSERT INTO municipality(municipality_id, name, department_id) VALUES (243, 'GUEOUL', 22);
INSERT INTO municipality(municipality_id, name, department_id) VALUES (244, 'KANENE NDIOB', 22);
INSERT INTO municipality(municipality_id, name, department_id) VALUES (245, 'LORO', 22);
INSERT INTO municipality(municipality_id, name, department_id) VALUES (246, 'SAGATTA GUETH', 22);
INSERT INTO municipality(municipality_id, name, department_id) VALUES (247, 'THIOLOM FALL', 22);
INSERT INTO municipality(municipality_id, name, department_id) VALUES (248, 'NGOURANE OUOLOF', 22);

-- create municipality for LINGUERE department
INSERT INTO municipality(municipality_id, name, department_id) VALUES (249, 'LINGUERE', 23);
INSERT INTO municipality(municipality_id, name, department_id) VALUES (250, 'DAHRA', 23);
INSERT INTO municipality(municipality_id, name, department_id) VALUES (251, 'BARKEDJI', 23);
INSERT INTO municipality(municipality_id, name, department_id) VALUES (252, 'GASSANE', 23);
INSERT INTO municipality(municipality_id, name, department_id) VALUES (253, 'THIARGNY', 23);
INSERT INTO municipality(municipality_id, name, department_id) VALUES (254, 'THIEL', 23);
INSERT INTO municipality(municipality_id, name, department_id) VALUES (255, 'DODJI', 23);
INSERT INTO municipality(municipality_id, name, department_id) VALUES (256, 'LABGAR', 23);
INSERT INTO municipality(municipality_id, name, department_id) VALUES (257, 'OUARKHOH', 23);
INSERT INTO municipality(municipality_id, name, department_id) VALUES (258, 'KAMB', 23);
INSERT INTO municipality(municipality_id, name, department_id) VALUES (259, 'MBOULA', 23);
INSERT INTO municipality(municipality_id, name, department_id) VALUES (260, 'TESSEKRE FORAGE', 23);
INSERT INTO municipality(municipality_id, name, department_id) VALUES (261, 'YANG YANG', 23);
INSERT INTO municipality(municipality_id, name, department_id) VALUES (262, 'MBEULEUKHE', 23);
INSERT INTO municipality(municipality_id, name, department_id) VALUES (263, 'BOULAL', 23);
INSERT INTO municipality(municipality_id, name, department_id) VALUES (264, 'DEALI', 23);
INSERT INTO municipality(municipality_id, name, department_id) VALUES (265, 'SAGATTA DJOLOF', 23);
INSERT INTO municipality(municipality_id, name, department_id) VALUES (266, 'THIAMENE DJOLOF', 23);
INSERT INTO municipality(municipality_id, name, department_id) VALUES (267, 'AFFE DJOLOFF', 23);

-- create municipality for LOUGA department
INSERT INTO municipality(municipality_id, name, department_id) VALUES (268, 'LOUGA', 24);
INSERT INTO municipality(municipality_id, name, department_id) VALUES (269, 'COKI', 24);
INSERT INTO municipality(municipality_id, name, department_id) VALUES (270, 'PETE OUARACK', 24);
INSERT INTO municipality(municipality_id, name, department_id) VALUES (271, 'THIAMENE CAYOR', 24);
INSERT INTO municipality(municipality_id, name, department_id) VALUES (272, 'GUET ARDO', 24);
INSERT INTO municipality(municipality_id, name, department_id) VALUES (273, 'NDIAGNE', 24);
INSERT INTO municipality(municipality_id, name, department_id) VALUES (268, 'GANDE', 24);
INSERT INTO municipality(municipality_id, name, department_id) VALUES (268, 'KEUR MOMAR SARR', 24);
INSERT INTO municipality(municipality_id, name, department_id) VALUES (268, 'NGUER MALAL', 24);
INSERT INTO municipality(municipality_id, name, department_id) VALUES (268, 'SYER', 24);
INSERT INTO municipality(municipality_id, name, department_id) VALUES (268, 'KELLE GUEYE', 24);
INSERT INTO municipality(municipality_id, name, department_id) VALUES (268, 'MBEDIENE', 24);
INSERT INTO municipality(municipality_id, name, department_id) VALUES (268, 'NGUIDILE', 24);
INSERT INTO municipality(municipality_id, name, department_id) VALUES (268, 'NIOMRE', 24);
INSERT INTO municipality(municipality_id, name, department_id) VALUES (268, 'LEONA', 24);
INSERT INTO municipality(municipality_id, name, department_id) VALUES (268, 'NGUEUNE SARR', 24);
INSERT INTO municipality(municipality_id, name, department_id) VALUES (268, 'SAKAL', 24);

-- Create department MATAM region
INSERT INTO department(department_id, name, region_id) VALUES (25, 'MATAM', 8);
INSERT INTO department(department_id, name, region_id) VALUES (26, 'KANEL', 8);
INSERT INTO department(department_id, name, region_id) VALUES (27, 'RANEROU FERLO', 8);

-- create municipality for MATAM department
INSERT INTO municipality(municipality_id, name, department_id) VALUES (269, 'MATAM', 25);
INSERT INTO municipality(municipality_id, name, department_id) VALUES (270, 'OUROSSOGUI', 25);
INSERT INTO municipality(municipality_id, name, department_id) VALUES (271, 'AGNAM-CIVOL', 25);
INSERT INTO municipality(municipality_id, name, department_id) VALUES (272, 'OREFONDE', 25);
INSERT INTO municipality(municipality_id, name, department_id) VALUES (273, 'DABIA', 25);
INSERT INTO municipality(municipality_id, name, department_id) VALUES (274, 'NGUIDILOGNE', 25);
INSERT INTO municipality(municipality_id, name, department_id) VALUES (275, 'THILOGNE', 25);
INSERT INTO municipality(municipality_id, name, department_id) VALUES (276, 'BOKIDIAWE', 25);
INSERT INTO municipality(municipality_id, name, department_id) VALUES (277, 'NABADJI-CIVOL', 25);
INSERT INTO municipality(municipality_id, name, department_id) VALUES (278, 'OGO', 25);

-- create municipality for KANEL department
INSERT INTO municipality(municipality_id, name, department_id) VALUES (279, 'KANEL', 26);
INSERT INTO municipality(municipality_id, name, department_id) VALUES (280, 'BOKILADJI', 26);
INSERT INTO municipality(municipality_id, name, department_id) VALUES (281, 'ORKADIERE', 26);
INSERT INTO municipality(municipality_id, name, department_id) VALUES (282, 'AOURE', 26);
INSERT INTO municipality(municipality_id, name, department_id) VALUES (283, 'DEMBANCANE', 26);
INSERT INTO municipality(municipality_id, name, department_id) VALUES (284, 'ODOBERE', 26);
INSERT INTO municipality(municipality_id, name, department_id) VALUES (285, 'SEMME', 26);
INSERT INTO municipality(municipality_id, name, department_id) VALUES (286, 'WAOUNDE', 26);
INSERT INTO municipality(municipality_id, name, department_id) VALUES (287, 'NDENDORY', 26);
INSERT INTO municipality(municipality_id, name, department_id) VALUES (288, 'OURO SIDY', 26);
INSERT INTO municipality(municipality_id, name, department_id) VALUES (289, 'HAMADY OUNARE', 26);
INSERT INTO municipality(municipality_id, name, department_id) VALUES (290, 'SINTHIOU BAMANBE-BANADJI', 26);

-- create municipality for RANEROU FERLO department
INSERT INTO municipality(municipality_id, name, department_id) VALUES (291, 'RANEROU', 27);
INSERT INTO municipality(municipality_id, name, department_id) VALUES (292, 'LOUGRE-THIOLY', 27);
INSERT INTO municipality(municipality_id, name, department_id) VALUES (293, 'VELINGARA', 27);
INSERT INTO municipality(municipality_id, name, department_id) VALUES (294, 'OUDALAYE', 27);

-- Create department SAINT LOUIS region
INSERT INTO department(department_id, name, region_id) VALUES (28, 'DAGANA', 9);
INSERT INTO department(department_id, name, region_id) VALUES (29, 'PODOR', 9);
INSERT INTO department(department_id, name, region_id) VALUES (30, 'SAINT LOUIS', 9);

-- create municipality for DAGANA department
INSERT INTO municipality(municipality_id, name, department_id) VALUES (295, 'DAGANA', 28);
INSERT INTO municipality(municipality_id, name, department_id) VALUES (296, 'RICHARD-TOLL', 28);
INSERT INTO municipality(municipality_id, name, department_id) VALUES (297, 'MBANE', 28);
INSERT INTO municipality(municipality_id, name, department_id) VALUES (298, 'BOKHOL', 28);
INSERT INTO municipality(municipality_id, name, department_id) VALUES (299, 'GAE', 28);
INSERT INTO municipality(municipality_id, name, department_id) VALUES (300, 'NDOMBO SANDJIRY', 28);
INSERT INTO municipality(municipality_id, name, department_id) VALUES (301, 'DIAMA', 28);
INSERT INTO municipality(municipality_id, name, department_id) VALUES (302, 'NGNITH', 28);
INSERT INTO municipality(municipality_id, name, department_id) VALUES (304, 'RONKH', 28);
INSERT INTO municipality(municipality_id, name, department_id) VALUES (305, 'ROSS-BETHIO', 28);
INSERT INTO municipality(municipality_id, name, department_id) VALUES (305, 'ROSSO-SENEGAL', 28);

-- create municipality for PODOR department
INSERT INTO municipality(municipality_id, name, department_id) VALUES (306, 'PODOR', 29);
INSERT INTO municipality(municipality_id, name, department_id) VALUES (307, 'NDIOUM', 29);
INSERT INTO municipality(municipality_id, name, department_id) VALUES (308, 'MEDINA NDIATHBE', 29);
INSERT INTO municipality(municipality_id, name, department_id) VALUES (309, 'DOUNGA-LAO', 29);
INSERT INTO municipality(municipality_id, name, department_id) VALUES (310, 'MERY', 29);
INSERT INTO municipality(municipality_id, name, department_id) VALUES (310, 'AERE LAO', 29);
INSERT INTO municipality(municipality_id, name, department_id) VALUES (311, 'GOLLERE', 29);
INSERT INTO municipality(municipality_id, name, department_id) VALUES (312, 'MBOUMBA', 29);
INSERT INTO municipality(municipality_id, name, department_id) VALUES (313, 'WALALDE', 29);
INSERT INTO municipality(municipality_id, name, department_id) VALUES (314, 'BOKE DIALLOUBE', 29);
INSERT INTO municipality(municipality_id, name, department_id) VALUES (315, 'MBOLO BIRANE', 29);
INSERT INTO municipality(municipality_id, name, department_id) VALUES (316, 'GALOYA TOUCOULEUR', 29);
INSERT INTO municipality(municipality_id, name, department_id) VALUES (317, 'PETE', 29);
INSERT INTO municipality(municipality_id, name, department_id) VALUES (318, 'FANAYE', 29);
INSERT INTO municipality(municipality_id, name, department_id) VALUES (319, 'NDIAYENE PENDAO', 29);
INSERT INTO municipality(municipality_id, name, department_id) VALUES (320, 'NDIANDANE', 29);
INSERT INTO municipality(municipality_id, name, department_id) VALUES (321, 'DODEL', 29);
INSERT INTO municipality(municipality_id, name, department_id) VALUES (322, 'GAMADJI SARE', 29);
INSERT INTO municipality(municipality_id, name, department_id) VALUES (323, 'GUEDE VILLAGE', 29);
INSERT INTO municipality(municipality_id, name, department_id) VALUES (324, 'BODE LAO', 29);
INSERT INTO municipality(municipality_id, name, department_id) VALUES (325, 'DEMETTE', 29);
INSERT INTO municipality(municipality_id, name, department_id) VALUES (326, 'GUEDE CHANTIER', 29);

-- create municipality for PODOR department
INSERT INTO municipality(municipality_id, name, department_id) VALUES (327, 'SAINT LOUIS', 30);
INSERT INTO municipality(municipality_id, name, department_id) VALUES (328, 'GANDON', 30);
INSERT INTO municipality(municipality_id, name, department_id) VALUES (329, 'FASS NGOM', 30);
INSERT INTO municipality(municipality_id, name, department_id) VALUES (330, 'N''DIEBENE', 30);
INSERT INTO municipality(municipality_id, name, department_id) VALUES (331, 'M''PAL', 30);

-- Create department TAMBACOUNDA region
INSERT INTO department(department_id, name, region_id) VALUES (31, 'BAKEL', 10);
INSERT INTO department(department_id, name, region_id) VALUES (32, 'TAMBACOUNDA', 10);
INSERT INTO department(department_id, name, region_id) VALUES (33, 'GOUDIRY', 10);
INSERT INTO department(department_id, name, region_id) VALUES (34, 'KOUMPENTOUM', 10);

-- create municipality for BAKEL department
INSERT INTO municipality(municipality_id, name, department_id) VALUES (332, 'BAKEL', 31);
INSERT INTO municipality(municipality_id, name, department_id) VALUES (333, 'GATHIARY', 31);
INSERT INTO municipality(municipality_id, name, department_id) VALUES (334, 'MADINA FOULBE', 31);
INSERT INTO municipality(municipality_id, name, department_id) VALUES (335, 'SADATOU', 31);
INSERT INTO municipality(municipality_id, name, department_id) VALUES (336, 'TOUMBOURA', 31);
INSERT INTO municipality(municipality_id, name, department_id) VALUES (337, 'BELE', 31);
INSERT INTO municipality(municipality_id, name, department_id) VALUES (338, 'SINTHIOU-FISSA', 31);
INSERT INTO municipality(municipality_id, name, department_id) VALUES (339, 'KIDIRA', 31);
INSERT INTO municipality(municipality_id, name, department_id) VALUES (340, 'BALLOU', 31);
INSERT INTO municipality(municipality_id, name, department_id) VALUES (341, 'GABOU', 31);
INSERT INTO municipality(municipality_id, name, department_id) VALUES (342, 'MOUDERY', 31);
INSERT INTO municipality(municipality_id, name, department_id) VALUES (343, 'DIAWARA', 31);

-- create municipality for TAMBACOUNDA department
INSERT INTO municipality(municipality_id, name, department_id) VALUES (344, 'TAMBACOUNDA', 32);
INSERT INTO municipality(municipality_id, name, department_id) VALUES (345, 'KOUSSANAR', 32);
INSERT INTO municipality(municipality_id, name, department_id) VALUES (346, 'SINTHIOU MALEM', 32);
INSERT INTO municipality(municipality_id, name, department_id) VALUES (347, 'MAKACOULIBATANG', 32);
INSERT INTO municipality(municipality_id, name, department_id) VALUES (348, 'N''DOGA BABACAR', 32);
INSERT INTO municipality(municipality_id, name, department_id) VALUES (349, 'NIANI TOUCOULEUR', 32);
INSERT INTO municipality(municipality_id, name, department_id) VALUES (350, 'DIALACOTO', 32);
INSERT INTO municipality(municipality_id, name, department_id) VALUES (351, 'MISSIRAH', 32);
INSERT INTO municipality(municipality_id, name, department_id) VALUES (352, 'NETTE BOULOU', 32);

-- create municipality for GOUDIRY department
INSERT INTO municipality(municipality_id, name, department_id) VALUES (353, 'GOUDIRY', 33);
INSERT INTO municipality(municipality_id, name, department_id) VALUES (354, 'BALA', 33);
INSERT INTO municipality(municipality_id, name, department_id) VALUES (355, 'GOUMBAYEL', 33);
INSERT INTO municipality(municipality_id, name, department_id) VALUES (356, 'KOAR', 33);
INSERT INTO municipality(municipality_id, name, department_id) VALUES (357, 'DOUGUE', 33);
INSERT INTO municipality(municipality_id, name, department_id) VALUES (358, 'BOYNGUEL BAMBA', 33);
INSERT INTO municipality(municipality_id, name, department_id) VALUES (359, 'KOUSSAN', 33);
INSERT INTO municipality(municipality_id, name, department_id) VALUES (360, 'SINTHIOU MAMADOU BOUBOU', 33);
INSERT INTO municipality(municipality_id, name, department_id) VALUES (361, 'BANI ISRAEL', 33);
INSERT INTO municipality(municipality_id, name, department_id) VALUES (362, 'BOUTOUCOUFARA', 33);
INSERT INTO municipality(municipality_id, name, department_id) VALUES (363, 'DIANKE MAKHA', 33);
INSERT INTO municipality(municipality_id, name, department_id) VALUES (364, 'KOMOTI', 33);
INSERT INTO municipality(municipality_id, name, department_id) VALUES (365, 'KOULOR', 33);
INSERT INTO municipality(municipality_id, name, department_id) VALUES (366, 'SINTHIOU BOCAR ALI', 33);
INSERT INTO municipality(municipality_id, name, department_id) VALUES (367, 'KOTHIARY', 33);

-- create municipality for KOUMPENTOUM department
INSERT INTO municipality(municipality_id, name, department_id) VALUES (368, 'KOUMPENTOUM', 34);
INSERT INTO municipality(municipality_id, name, department_id) VALUES (369, 'BAMBA THIALENE', 34);
INSERT INTO municipality(municipality_id, name, department_id) VALUES (370, 'KAHENE', 34);
INSERT INTO municipality(municipality_id, name, department_id) VALUES (371, 'MERETO', 34);
INSERT INTO municipality(municipality_id, name, department_id) VALUES (372, 'N''DAME ', 34);
INSERT INTO municipality(municipality_id, name, department_id) VALUES (373, 'KOUTHIA GAYDI', 34);
INSERT INTO municipality(municipality_id, name, department_id) VALUES (374, 'KOUTHIABA WOLOF', 34);
INSERT INTO municipality(municipality_id, name, department_id) VALUES (375, 'PASS KOTO', 34);
INSERT INTO municipality(municipality_id, name, department_id) VALUES (376, 'PAYAR', 34);
INSERT INTO municipality(municipality_id, name, department_id) VALUES (377, 'MALEM NIANI', 34);

-- Create department THIÈS region
INSERT INTO department(department_id, name, region_id) VALUES (35, 'M''BOUR', 11);
INSERT INTO department(department_id, name, region_id) VALUES (36, 'THIES', 11);
INSERT INTO department(department_id, name, region_id) VALUES (37, 'TIVAOUANE', 11);

-- create municipality for M’BOUR department
INSERT INTO municipality(municipality_id, name, department_id) VALUES (378, 'JOAL- FADIOUTH', 35);
INSERT INTO municipality(municipality_id, name, department_id) VALUES (379, 'M''BOUR', 35);
INSERT INTO municipality(municipality_id, name, department_id) VALUES (380, 'FISSEL', 35);
INSERT INTO municipality(municipality_id, name, department_id) VALUES (381, 'N''DIAGANIAO ', 35);
INSERT INTO municipality(municipality_id, name, department_id) VALUES (382, 'N''GUENIENE ', 35);
INSERT INTO municipality(municipality_id, name, department_id) VALUES (383, 'SANDIARA', 35);
INSERT INTO municipality(municipality_id, name, department_id) VALUES (384, 'SESSENE', 35);
INSERT INTO municipality(municipality_id, name, department_id) VALUES (385, 'THIADIAYE', 35);
INSERT INTO municipality(municipality_id, name, department_id) VALUES (386, 'MALICOUNDA', 35);
INSERT INTO municipality(municipality_id, name, department_id) VALUES (387, 'DIASS', 35);
INSERT INTO municipality(municipality_id, name, department_id) VALUES (389, 'SINDIA', 35);
INSERT INTO municipality(municipality_id, name, department_id) VALUES (390, 'NGUEKOKH', 35);
INSERT INTO municipality(municipality_id, name, department_id) VALUES (391, 'N''GAPAROU', 35);
INSERT INTO municipality(municipality_id, name, department_id) VALUES (392, 'POPENGUINE', 35);
INSERT INTO municipality(municipality_id, name, department_id) VALUES (393, 'SALY PORTUDAL', 35);
INSERT INTO municipality(municipality_id, name, department_id) VALUES (394, 'SOMONE', 35);

-- create municipality for THIES department
INSERT INTO municipality(municipality_id, name, department_id) VALUES (395, 'THIES NORD', 36);
INSERT INTO municipality(municipality_id, name, department_id) VALUES (396, 'THIES EST', 36);
INSERT INTO municipality(municipality_id, name, department_id) VALUES (397, 'THIÈS OUEST', 36);
INSERT INTO municipality(municipality_id, name, department_id) VALUES (398, 'KHOMBOLE', 36);
INSERT INTO municipality(municipality_id, name, department_id) VALUES (399, 'POUT', 36);
INSERT INTO municipality(municipality_id, name, department_id) VALUES (400, 'NOTTO', 36);
INSERT INTO municipality(municipality_id, name, department_id) VALUES (401, 'TASSETTE', 36);
INSERT INTO municipality(municipality_id, name, department_id) VALUES (402, 'N''DIEYENE SIRAKH', 36);
INSERT INTO municipality(municipality_id, name, department_id) VALUES (403, 'N''GOUNDIANE ', 36);
INSERT INTO municipality(municipality_id, name, department_id) VALUES (404, 'THIENABA', 36);
INSERT INTO municipality(municipality_id, name, department_id) VALUES (405, 'TOUBA TOUL', 36);
INSERT INTO municipality(municipality_id, name, department_id) VALUES (406, 'DIENDER GUEDJI', 36);
INSERT INTO municipality(municipality_id, name, department_id) VALUES (407, 'FANDENE', 36);
INSERT INTO municipality(municipality_id, name, department_id) VALUES (408, 'KEUR MOUSSA', 36);
INSERT INTO municipality(municipality_id, name, department_id) VALUES (409, 'CAYAR', 36);

-- create municipality for TIVAOUANE department
INSERT INTO municipality(municipality_id, name, department_id) VALUES (410, 'MEKHE', 37);
INSERT INTO municipality(municipality_id, name, department_id) VALUES (411, 'TIVAOUANE', 37);
INSERT INTO municipality(municipality_id, name, department_id) VALUES (412, 'MEOUANE', 37);
INSERT INTO municipality(municipality_id, name, department_id) VALUES (413, 'TAIBA N''DIAYE', 37);
INSERT INTO municipality(municipality_id, name, department_id) VALUES (414, 'DAROU KHOUDOSS', 37);
INSERT INTO municipality(municipality_id, name, department_id) VALUES (415, 'M''BORO', 37);
INSERT INTO municipality(municipality_id, name, department_id) VALUES (416, 'KOUL', 37);
INSERT INTO municipality(municipality_id, name, department_id) VALUES (417, 'MERINA DAKHAR', 37);
INSERT INTO municipality(municipality_id, name, department_id) VALUES (418, 'PEKESSE', 37);
INSERT INTO municipality(municipality_id, name, department_id) VALUES (419, 'M''BAYENE', 37);
INSERT INTO municipality(municipality_id, name, department_id) VALUES (420, 'N''GANDIOUF', 37);
INSERT INTO municipality(municipality_id, name, department_id) VALUES (421, 'NIAKHENE', 37);
INSERT INTO municipality(municipality_id, name, department_id) VALUES (422, 'THILMAKHA', 37);
INSERT INTO municipality(municipality_id, name, department_id) VALUES (423, 'CHERIF LÖ', 37);
INSERT INTO municipality(municipality_id, name, department_id) VALUES (424, 'MONT - ROLLAND', 37);
INSERT INTO municipality(municipality_id, name, department_id) VALUES (425, 'NOTTO GOUYE DIAMA', 37);
INSERT INTO municipality(municipality_id, name, department_id) VALUES (426, 'PIRE GOUREYE', 37);
INSERT INTO municipality(municipality_id, name, department_id) VALUES (427, 'PAMBAL', 37);

-- Create department ZIGUINCHOR region
INSERT INTO department(department_id, name, region_id) VALUES (38, 'BIGNONA', 12);
INSERT INTO department(department_id, name, region_id) VALUES (39, 'OUSSOUYE', 12);
INSERT INTO department(department_id, name, region_id) VALUES (40, 'ZIGUINCHOR', 12);

-- create municipality for BIGNONA department
INSERT INTO municipality(municipality_id, name, department_id) VALUES (428, 'COM. BIGNONA', 38);
INSERT INTO municipality(municipality_id, name, department_id) VALUES (429, 'THIONCK-ESSYL', 38);
INSERT INTO municipality(municipality_id, name, department_id) VALUES (430, 'DJIBIDIONE', 38);
INSERT INTO municipality(municipality_id, name, department_id) VALUES (431, 'OULAMPANE', 38);
INSERT INTO municipality(municipality_id, name, department_id) VALUES (432, 'SINDIAN', 38);
INSERT INTO municipality(municipality_id, name, department_id) VALUES (433, 'SUELLE', 38);
INSERT INTO municipality(municipality_id, name, department_id) VALUES (434, 'BALINGORE', 38);
INSERT INTO municipality(municipality_id, name, department_id) VALUES (435, 'DIEGOUNE', 38);
INSERT INTO municipality(municipality_id, name, department_id) VALUES (436, 'KARTHIACK', 38);
INSERT INTO municipality(municipality_id, name, department_id) VALUES (437, 'MANGAGOULACK', 38);
INSERT INTO municipality(municipality_id, name, department_id) VALUES (438, 'MLOMP', 38);
INSERT INTO municipality(municipality_id, name, department_id) VALUES (439, 'COUBALAN', 38);
INSERT INTO municipality(municipality_id, name, department_id) VALUES (440, 'NIAMONE', 38);
INSERT INTO municipality(municipality_id, name, department_id) VALUES (441, 'OUONCK', 38);
INSERT INTO municipality(municipality_id, name, department_id) VALUES (442, 'TENGHORY', 38);
INSERT INTO municipality(municipality_id, name, department_id) VALUES (443, 'DJINAKI', 38);
INSERT INTO municipality(municipality_id, name, department_id) VALUES (444, 'KAFOUNTINE', 38);
INSERT INTO municipality(municipality_id, name, department_id) VALUES (445, 'KATABAI', 38);
INSERT INTO municipality(municipality_id, name, department_id) VALUES (446, 'DIOULOULOU', 38);

-- create municipality for OUSSOUYE department
INSERT INTO municipality(municipality_id, name, department_id) VALUES (447, 'OUSSOUYE', 39);
INSERT INTO municipality(municipality_id, name, department_id) VALUES (448, 'DJEMBERING', 39);
INSERT INTO municipality(municipality_id, name, department_id) VALUES (449, 'SANTHIABA MANJACQUE', 39);
INSERT INTO municipality(municipality_id, name, department_id) VALUES (450, 'MLOMP', 39);
INSERT INTO municipality(municipality_id, name, department_id) VALUES (451, 'OUKOUT', 39);

-- create municipality for ZIGUINCHOR department

INSERT INTO municipality(municipality_id, name, department_id) VALUES (452, ' ZIGUINCHOR', 40);
INSERT INTO municipality(municipality_id, name, department_id) VALUES (453, 'ADEANE', 40);
INSERT INTO municipality(municipality_id, name, department_id) VALUES (454, 'BOUTOUPA CAMARACOUNDA', 40);
INSERT INTO municipality(municipality_id, name, department_id) VALUES (455, 'NIAGUIS', 40);
INSERT INTO municipality(municipality_id, name, department_id) VALUES (456, 'ENAMPORE', 40);
INSERT INTO municipality(municipality_id, name, department_id) VALUES (457, 'NYASSIA', 40);

-- Create department KOLDA region
INSERT INTO department(department_id, name, region_id) VALUES (41, 'KOLDA', 13);
INSERT INTO department(department_id, name, region_id) VALUES (42, 'VELINGARA', 13);
INSERT INTO department(department_id, name, region_id) VALUES (43, 'MEDINA YORO', 13);
INSERT INTO department(department_id, name, region_id) VALUES (44, 'FOULAH', 13);

-- create municipality for KOLDA department
INSERT INTO municipality(municipality_id, name, department_id) VALUES (458, 'KOLDA', 41);
INSERT INTO municipality(municipality_id, name, department_id) VALUES (459, 'DIOULACOLON', 41);
INSERT INTO municipality(municipality_id, name, department_id) VALUES (460, 'MEDINA EL HADJI', 41);
INSERT INTO municipality(municipality_id, name, department_id) VALUES (461, 'TANKANTO ESCALE', 41);
INSERT INTO municipality(municipality_id, name, department_id) VALUES (462, 'GUIRO YERO BOCAR', 41);
INSERT INTO municipality(municipality_id, name, department_id) VALUES (463, 'SALIKEGNE', 41);
INSERT INTO municipality(municipality_id, name, department_id) VALUES (464, 'SARE YOBA DIEGA', 41);
INSERT INTO municipality(municipality_id, name, department_id) VALUES (465, 'BAGADADJI', 41);
INSERT INTO municipality(municipality_id, name, department_id) VALUES (466, 'COUMBACARA', 41);
INSERT INTO municipality(municipality_id, name, department_id) VALUES (467, 'MAMPATIM', 41);
INSERT INTO municipality(municipality_id, name, department_id) VALUES (468, 'DIALAMBERE', 41);
INSERT INTO municipality(municipality_id, name, department_id) VALUES (469, 'MEDINA CHERIF', 41);
INSERT INTO municipality(municipality_id, name, department_id) VALUES (470, 'DABO', 41);
INSERT INTO municipality(municipality_id, name, department_id) VALUES (471, 'SARE BIDJI', 41);
INSERT INTO municipality(municipality_id, name, department_id) VALUES (472, 'THIETTY', 41);

-- create municipality for VELINGARA department
INSERT INTO municipality(municipality_id, name, department_id) VALUES (473, 'VELINGARA', 42);
INSERT INTO municipality(municipality_id, name, department_id) VALUES (474, 'BONCONTO', 42);
INSERT INTO municipality(municipality_id, name, department_id) VALUES (475, 'LINKERING', 42);
INSERT INTO municipality(municipality_id, name, department_id) VALUES (476, 'MEDINA GOUNASS', 42);
INSERT INTO municipality(municipality_id, name, department_id) VALUES (477, 'SINTHIANG KOUNDARA', 42);
INSERT INTO municipality(municipality_id, name, department_id) VALUES (478, 'OUASSADOU', 42);
INSERT INTO municipality(municipality_id, name, department_id) VALUES (479, 'PAROUMBA', 42);
INSERT INTO municipality(municipality_id, name, department_id) VALUES (480, 'PAKOUR', 42);
INSERT INTO municipality(municipality_id, name, department_id) VALUES (481, 'KANDIA', 42);
INSERT INTO municipality(municipality_id, name, department_id) VALUES (482, 'SARE COLY SALLE', 42);
INSERT INTO municipality(municipality_id, name, department_id) VALUES (483, 'NEMATABA', 42);
INSERT INTO municipality(municipality_id, name, department_id) VALUES (484, 'KANDIAYE', 42);
INSERT INTO municipality(municipality_id, name, department_id) VALUES (485, 'DIAOUBE', 42);
INSERT INTO municipality(municipality_id, name, department_id) VALUES (486, 'KABENDOU', 42);
INSERT INTO municipality(municipality_id, name, department_id) VALUES (487, 'KOUNKANE', 42);

-- create municipality for MEDINA YORO department
INSERT INTO municipality(municipality_id, name, department_id) VALUES (488, 'MEDINA YORO', 43);

-- create municipality for FOULAH department
INSERT INTO municipality(municipality_id, name, department_id) VALUES (489, 'FOULAH', 44);
INSERT INTO municipality(municipality_id, name, department_id) VALUES (490, 'MFAFACOUROU', 44);
INSERT INTO municipality(municipality_id, name, department_id) VALUES (491, 'BADION', 44);
INSERT INTO municipality(municipality_id, name, department_id) VALUES (492, 'NDORNA', 44);
INSERT INTO municipality(municipality_id, name, department_id) VALUES (493, 'BIGNARABE', 44);
INSERT INTO municipality(municipality_id, name, department_id) VALUES (494, 'BOUROUCO', 44);
INSERT INTO municipality(municipality_id, name, department_id) VALUES (495, 'KOULINTO', 44);
INSERT INTO municipality(municipality_id, name, department_id) VALUES (496, 'DINGUIRAYE', 44);
INSERT INTO municipality(municipality_id, name, department_id) VALUES (497, 'KEREWANE', 44);
INSERT INTO municipality(municipality_id, name, department_id) VALUES (498, 'NIAMING', 44);
INSERT INTO municipality(municipality_id, name, department_id) VALUES (499, 'PATA', 44);

-- Create department SEDHIOU region

INSERT INTO department(department_id, name, region_id) VALUES (45, 'SEDHIOU', 14);
INSERT INTO department(department_id, name, region_id) VALUES (46, 'BOUNKILING', 14);
INSERT INTO department(department_id, name, region_id) VALUES (47, 'GOUDOMP', 14);

-- create municipality for SEDHIOU department
INSERT INTO municipality(municipality_id, name, department_id) VALUES (500, 'SEDHIOU', 45);
INSERT INTO municipality(municipality_id, name, department_id) VALUES (501, 'MARSASSOUM', 45);
INSERT INTO municipality(municipality_id, name, department_id) VALUES (502, 'DIENDE', 45);
INSERT INTO municipality(municipality_id, name, department_id) VALUES (503, 'SAKAR', 45);
INSERT INTO municipality(municipality_id, name, department_id) VALUES (504, 'DIANNAH BA', 45);
INSERT INTO municipality(municipality_id, name, department_id) VALUES (505, 'KOUSSY', 45);
INSERT INTO municipality(municipality_id, name, department_id) VALUES (506, 'OUDOUCAR', 45);
INSERT INTO municipality(municipality_id, name, department_id) VALUES (507, 'SAMA KANTA PEULH', 45);
INSERT INTO municipality(municipality_id, name, department_id) VALUES (508, 'DIANAH MALARY', 45);
INSERT INTO municipality(municipality_id, name, department_id) VALUES (509, 'BENET - BIJINI', 45);
INSERT INTO municipality(municipality_id, name, department_id) VALUES (510, 'SANSAMBA', 45);
INSERT INTO municipality(municipality_id, name, department_id) VALUES (511, 'DJIBABOUYA', 45);
INSERT INTO municipality(municipality_id, name, department_id) VALUES (512, 'BAMBALI', 45);
INSERT INTO municipality(municipality_id, name, department_id) VALUES (513, 'DJIREDJI', 45);

-- create municipality for BOUNKILING department
INSERT INTO municipality(municipality_id, name, department_id) VALUES (514, 'BOUNKILING', 46);
INSERT INTO municipality(municipality_id, name, department_id) VALUES (515, 'BOGHAL', 46);
INSERT INTO municipality(municipality_id, name, department_id) VALUES (516, 'TANKON', 46);
INSERT INTO municipality(municipality_id, name, department_id) VALUES (517, 'DJINANY', 46);
INSERT INTO municipality(municipality_id, name, department_id) VALUES (518, 'NDIAMALATHIEL', 46);
INSERT INTO municipality(municipality_id, name, department_id) VALUES (519, 'NDIAMACOUTA', 46);
INSERT INTO municipality(municipality_id, name, department_id) VALUES (520, 'BONA', 46);
INSERT INTO municipality(municipality_id, name, department_id) VALUES (521, 'DIACOUNDA', 46);
INSERT INTO municipality(municipality_id, name, department_id) VALUES (522, 'INOR', 46);
INSERT INTO municipality(municipality_id, name, department_id) VALUES (523, 'KANDION MANGANA', 46);
INSERT INTO municipality(municipality_id, name, department_id) VALUES (524, 'DIAROUME', 46);
INSERT INTO municipality(municipality_id, name, department_id) VALUES (525, 'DIAMBATY', 46);
INSERT INTO municipality(municipality_id, name, department_id) VALUES (526, 'FAOUNE', 46);
INSERT INTO municipality(municipality_id, name, department_id) VALUES (527, 'MADINA WANDIFA', 46);

-- create municipality for GOUDOMP department
INSERT INTO municipality(municipality_id, name, department_id) VALUES (528, 'GOUDOMP', 47);
INSERT INTO municipality(municipality_id, name, department_id) VALUES (529, 'DJIBANAR', 47);
INSERT INTO municipality(municipality_id, name, department_id) VALUES (530, 'KAOUR', 47);
INSERT INTO municipality(municipality_id, name, department_id) VALUES (531, 'MANGAROUNGOU SANTO', 47);
INSERT INTO municipality(municipality_id, name, department_id) VALUES (532, 'SIMBADI BALANTE', 47);
INSERT INTO municipality(municipality_id, name, department_id) VALUES (533, 'YARANG BALANTE', 47);
INSERT INTO municipality(municipality_id, name, department_id) VALUES (534, 'DIATTACOUNDA', 47);
INSERT INTO municipality(municipality_id, name, department_id) VALUES (535, 'SAMINE', 47);
INSERT INTO municipality(municipality_id, name, department_id) VALUES (536, 'KARANTABA', 47);
INSERT INTO municipality(municipality_id, name, department_id) VALUES (537, 'KOLIBANTANG', 47);
INSERT INTO municipality(municipality_id, name, department_id) VALUES (538, 'NIAGHA', 47);
INSERT INTO municipality(municipality_id, name, department_id) VALUES (538, 'SIMBANDI BRASSOU', 47);
INSERT INTO municipality(municipality_id, name, department_id) VALUES (542, 'BAGHERE', 47);
INSERT INTO municipality(municipality_id, name, department_id) VALUES (544, 'DIOUBOUDOU', 47);
INSERT INTO municipality(municipality_id, name, department_id) VALUES (545, 'TANAFF', 47);
