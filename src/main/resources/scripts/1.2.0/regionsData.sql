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
INSERT INTO municipality(municipality_id, name, department_id) VALUES (56, 'DINGUIRAYE', 6);
INSERT INTO municipality(municipality_id, name, department_id) VALUES (57, 'KEUR SAMBA KANE', 6);
INSERT INTO municipality(municipality_id, name, department_id) VALUES (58, 'GAWANE', 6);
INSERT INTO municipality(municipality_id, name, department_id) VALUES (59, 'LAMBAYE', 6);
INSERT INTO municipality(municipality_id, name, department_id) VALUES (60, 'N''GOGOM ', 6);
INSERT INTO municipality(municipality_id, name, department_id) VALUES (61, 'REFANE', 6);
INSERT INTO municipality(municipality_id, name, department_id) VALUES (62, 'DANGALMA', 6);
INSERT INTO municipality(municipality_id, name, department_id) VALUES (63, 'N''DONDOL ', 6);
INSERT INTO municipality(municipality_id, name, department_id) VALUES (64, 'N''GOYE', 6);
INSERT INTO municipality(municipality_id, name, department_id) VALUES (65, 'N''GOYE', 6);
INSERT INTO municipality(municipality_id, name, department_id) VALUES (66, 'THIAKAR', 6);

-- Create municipality DIOURBEL department
INSERT INTO municipality(municipality_id, name, department_id) VALUES (67, 'DIOURBEL', 7);
INSERT INTO municipality(municipality_id, name, department_id) VALUES (68, 'DANKH SENE', 7);
INSERT INTO municipality(municipality_id, name, department_id) VALUES (69, 'DANKH SENE', 7);
INSERT INTO municipality(municipality_id, name, department_id) VALUES (70, 'N''DINDY ', 7);
INSERT INTO municipality(municipality_id, name, department_id) VALUES (71, 'KEUR N''GALGOU', 7);
INSERT INTO municipality(municipality_id, name, department_id) VALUES (72, 'TAIBA MOUTOUPHA', 7);
INSERT INTO municipality(municipality_id, name, department_id) VALUES (73, 'TOUBA LAPPE', 7);
INSERT INTO municipality(municipality_id, name, department_id) VALUES (74, 'N''DOULO', 7);
INSERT INTO municipality(municipality_id, name, department_id) VALUES (75, 'N''GOHE', 7);
INSERT INTO municipality(municipality_id, name, department_id) VALUES (76, 'PATAR', 7);
INSERT INTO municipality(municipality_id, name, department_id) VALUES (77, 'TOCKY GARE', 7);
INSERT INTO municipality(municipality_id, name, department_id) VALUES (78, 'TOURE M''BONDE', 7);
-- Create municipality MBACKE department
INSERT INTO municipality(municipality_id, name, department_id) VALUES (79, 'M''BACKE', 8);
INSERT INTO municipality(municipality_id, name, department_id) VALUES (80, 'DENDEYE GOUYE GUI', 8);
INSERT INTO municipality(municipality_id, name, department_id) VALUES (81, 'DAROU SALAM TYP', 8);
INSERT INTO municipality(municipality_id, name, department_id) VALUES (82, 'KAEL', 8);
INSERT INTO municipality(municipality_id, name, department_id) VALUES (84, 'MADINA', 8);
INSERT INTO municipality(municipality_id, name, department_id) VALUES (85, 'N''DIOUMANE T. THIEKENE', 8);
INSERT INTO municipality(municipality_id, name, department_id) VALUES (86, 'TOUBA M''BOUL', 8);
INSERT INTO municipality(municipality_id, name, department_id) VALUES (87, 'DAROU NAHIM', 8);
INSERT INTO municipality(municipality_id, name, department_id) VALUES (88, 'TAIBA TIECKENE', 8);
INSERT INTO municipality(municipality_id, name, department_id) VALUES (89, 'DALLA N''GABOU', 8);
INSERT INTO municipality(municipality_id, name, department_id) VALUES (90, 'MISSIRAH', 8);
INSERT INTO municipality(municipality_id, name, department_id) VALUES (91, 'N''GHAYE', 8);
INSERT INTO municipality(municipality_id, name, department_id) VALUES (92, 'TOUBA FALL', 8);
INSERT INTO municipality(municipality_id, name, department_id) VALUES (93, 'TOUBA MOSQUEE', 8);
INSERT INTO municipality(municipality_id, name, department_id) VALUES (94, 'SADIO', 8);
INSERT INTO municipality(municipality_id, name, department_id) VALUES (95, 'TAÏF', 8);

-- Create department FATICK region
INSERT INTO department(department_id, name, region_id) VALUES (9, 'FATICK', 3);
INSERT INTO department(department_id, name, region_id) VALUES (10, 'FOUNDIOUGNE', 3);
INSERT INTO department(department_id, name, region_id) VALUES (11, 'GOSSAS', 3);

-- Create municipality FATICK department
INSERT INTO municipality(municipality_id, name, department_id) VALUES (96, 'FATICK', 9);
INSERT INTO municipality(municipality_id, name, department_id) VALUES (97, 'DIOFIOR', 9);
INSERT INTO municipality(municipality_id, name, department_id) VALUES (98, 'DIAOULE', 9);
INSERT INTO municipality(municipality_id, name, department_id) VALUES (99, 'MBELACADIAO', 9);
INSERT INTO municipality(municipality_id, name, department_id) VALUES (100, 'NDIOB', 9);
INSERT INTO municipality(municipality_id, name, department_id) VALUES (101, 'THIARE NDIALGUI', 9);
INSERT INTO municipality(municipality_id, name, department_id) VALUES (102, 'DIAKHAO', 9);
INSERT INTO municipality(municipality_id, name, department_id) VALUES (103, 'FIMELA', 9);
INSERT INTO municipality(municipality_id, name, department_id) VALUES (104, 'LOUL-SESSENE', 9);
INSERT INTO municipality(municipality_id, name, department_id) VALUES (105, 'PALMARIN FACAO', 9);
INSERT INTO municipality(municipality_id, name, department_id) VALUES (106, 'DJILASSE', 9);
INSERT INTO municipality(municipality_id, name, department_id) VALUES (107, 'NGAYOKHEME', 9);
INSERT INTO municipality(municipality_id, name, department_id) VALUES (108, 'NIAKHAR', 9);
INSERT INTO municipality(municipality_id, name, department_id) VALUES (109, 'PATAR', 9);
INSERT INTO municipality(municipality_id, name, department_id) VALUES (110, 'DIARERE', 9);
INSERT INTO municipality(municipality_id, name, department_id) VALUES (111, 'DIOUROUP', 9);
INSERT INTO municipality(municipality_id, name, department_id) VALUES (112, 'TATTAGUINE', 9);

-- Create municipality FOUNDIOUGNE department
INSERT INTO municipality(municipality_id, name, department_id) VALUES (113, 'FOUNDIOUGNE', 10);
INSERT INTO municipality(municipality_id, name, department_id) VALUES (114, 'SOKONE', 10);
INSERT INTO municipality(municipality_id, name, department_id) VALUES (115, 'DJILOR', 10);
INSERT INTO municipality(municipality_id, name, department_id) VALUES (116, 'DIOSSONG', 10);
INSERT INTO municipality(municipality_id, name, department_id) VALUES (117, 'DIAGANE BARKA', 10);
INSERT INTO municipality(municipality_id, name, department_id) VALUES (118, 'MBAM', 10);
INSERT INTO municipality(municipality_id, name, department_id) VALUES (119, 'NIASSENE', 10);
INSERT INTO municipality(municipality_id, name, department_id) VALUES (120, 'PASSY', 10);
INSERT INTO municipality(municipality_id, name, department_id) VALUES (121, 'SOUM', 10);
INSERT INTO municipality(municipality_id, name, department_id) VALUES (122, 'BASSOUL', 10);
INSERT INTO municipality(municipality_id, name, department_id) VALUES (123, 'DIONEWAR', 10);
INSERT INTO municipality(municipality_id, name, department_id) VALUES (124, 'DJIRNDA', 10);
INSERT INTO municipality(municipality_id, name, department_id) VALUES (125, 'KEUR SALOUM DIANE', 10);
INSERT INTO municipality(municipality_id, name, department_id) VALUES (126, 'KEUR SAMBA GUEYE', 10);
INSERT INTO municipality(municipality_id, name, department_id) VALUES (127, 'NIORO ALASSANE', 10);
INSERT INTO municipality(municipality_id, name, department_id) VALUES (128, 'TALL', 10);
INSERT INTO municipality(municipality_id, name, department_id) VALUES (129, 'TOUBACOUTA', 10);
INSERT INTO municipality(municipality_id, name, department_id) VALUES (130, 'KARANG POSTE', 10);

-- Create municipality GOSSAS department
INSERT INTO municipality(municipality_id, name, department_id) VALUES (131, 'GOSSAS', 11);
INSERT INTO municipality(municipality_id, name, department_id) VALUES (132, 'COLOBANE', 11);
INSERT INTO municipality(municipality_id, name, department_id) VALUES (133, 'MBAR', 11);
INSERT INTO municipality(municipality_id, name, department_id) VALUES (134, 'NDIENE LAGANE', 11);
INSERT INTO municipality(municipality_id, name, department_id) VALUES (135, 'OUADIOUR', 11);
INSERT INTO municipality(municipality_id, name, department_id) VALUES (136, 'PATAR LIA', 11);

-- Create department KAFFRINE region
INSERT INTO department(department_id, name, region_id) VALUES (12, 'KAFFRINE', 4);
INSERT INTO department(department_id, name, region_id) VALUES (13, 'BIRKELANE', 4);
INSERT INTO department(department_id, name, region_id) VALUES (14, 'KOUNGHEUL', 4);
INSERT INTO department(department_id, name, region_id) VALUES (15, 'MALEM HODDAR', 4);

-- Create municipality for KAFFRINE department
INSERT INTO municipality(municipality_id, name, department_id) VALUES (137, 'KAFFRINE', 12);
INSERT INTO municipality(municipality_id, name, department_id) VALUES (138, 'BOULEL', 12);
INSERT INTO municipality(municipality_id, name, department_id) VALUES (139, 'GNIBY', 12);
INSERT INTO municipality(municipality_id, name, department_id) VALUES (140, 'KAHI', 12);
INSERT INTO municipality(municipality_id, name, department_id) VALUES (141, 'DIOKOUL M’BELBOUCK', 12);
INSERT INTO municipality(municipality_id, name, department_id) VALUES (142, 'KATHIOTE', 12);
INSERT INTO municipality(municipality_id, name, department_id) VALUES (143, 'MEDINATOUL SALAM 2', 12);
INSERT INTO municipality(municipality_id, name, department_id) VALUES (144, 'DIAMAGADIO', 12);
INSERT INTO municipality(municipality_id, name, department_id) VALUES (145, 'N''GANDA', 12);

-- Create municipality for BIRKELANE department
INSERT INTO municipality(municipality_id, name, department_id) VALUES (146, 'BIRKELANE', 13);
INSERT INTO municipality(municipality_id, name, department_id) VALUES (147, 'KEUR M''BOUKI', 13);
INSERT INTO municipality(municipality_id, name, department_id) VALUES (148, 'TOUBA M''BELLA', 13);
INSERT INTO municipality(municipality_id, name, department_id) VALUES (149, 'DIAMAL', 13);
INSERT INTO municipality(municipality_id, name, department_id) VALUES (150, 'MABO', 13);
INSERT INTO municipality(municipality_id, name, department_id) VALUES (151, 'N''DIOGNICK', 13);
INSERT INTO municipality(municipality_id, name, department_id) VALUES (152, 'MBEULEUP', 13);
INSERT INTO municipality(municipality_id, name, department_id) VALUES (153, 'SEGRE GATTA', 13);

-- Create municipality for KOUNGHEUL department
INSERT INTO municipality(municipality_id, name, department_id) VALUES (154, 'KOUNGHEUL', 14);
INSERT INTO municipality(municipality_id, name, department_id) VALUES (155, 'SALY ESCALE', 14);
INSERT INTO municipality(municipality_id, name, department_id) VALUES (156, 'FASS THIEKENE', 14);
INSERT INTO municipality(municipality_id, name, department_id) VALUES (157, 'IDA MOURIDE', 14);
INSERT INTO municipality(municipality_id, name, department_id) VALUES (158, 'LOUR ESCALE', 14);
INSERT INTO municipality(municipality_id, name, department_id) VALUES (159, 'RIBOT ESCALE', 14);
INSERT INTO municipality(municipality_id, name, department_id) VALUES (160, 'GAINTHE PATHE', 14);
INSERT INTO municipality(municipality_id, name, department_id) VALUES (161, 'MAKA YOP', 14);
INSERT INTO municipality(municipality_id, name, department_id) VALUES (162, 'MISSIRAH WADENE', 14);

-- Create municipality for MALEM HODDAR department
INSERT INTO municipality(municipality_id, name, department_id) VALUES (163, 'MALEM HODDAR', 15);
INSERT INTO municipality(municipality_id, name, department_id) VALUES (164, 'DAROU MINAM II', 15);
INSERT INTO municipality(municipality_id, name, department_id) VALUES (165, 'N''DIOUM N''GAINTH', 15);
INSERT INTO municipality(municipality_id, name, department_id) VALUES (166, 'KHELCOM', 15);
INSERT INTO municipality(municipality_id, name, department_id) VALUES (167, 'NDIOBENE SAMBA LAMO', 15);
INSERT INTO municipality(municipality_id, name, department_id) VALUES (168, 'DIANKE SOUF', 15);
INSERT INTO municipality(municipality_id, name, department_id) VALUES (169, 'SAGNA', 15);

-- Create department KAOLACK region
INSERT INTO department(department_id, name, region_id) VALUES (16, 'KAOLACK', 5);
INSERT INTO department(department_id, name, region_id) VALUES (17, 'NIORO', 5);
INSERT INTO department(department_id, name, region_id) VALUES (18, 'GUINGUINEO', 5);

-- Create municipality for KAOLACK department
INSERT INTO municipality(municipality_id, name, department_id) VALUES (170, 'KAOLACK', 16);
INSERT INTO municipality(municipality_id, name, department_id) VALUES (171, 'KAHONE', 16);
INSERT INTO municipality(municipality_id, name, department_id) VALUES (172, 'KEUR SOCE', 16);
INSERT INTO municipality(municipality_id, name, department_id) VALUES (173, 'NDIAFFATE', 16);
INSERT INTO municipality(municipality_id, name, department_id) VALUES (174, 'NDIEDIENG', 16);
INSERT INTO municipality(municipality_id, name, department_id) VALUES (175, 'LATMINGUE', 16);
INSERT INTO municipality(municipality_id, name, department_id) VALUES (176, 'THIARE', 16);
INSERT INTO municipality(municipality_id, name, department_id) VALUES (177, 'KEUR BAKA', 16);
INSERT INTO municipality(municipality_id, name, department_id) VALUES (178, 'NDOFFANE', 16);
INSERT INTO municipality(municipality_id, name, department_id) VALUES (179, 'DYA', 16);
INSERT INTO municipality(municipality_id, name, department_id) VALUES (180, 'NDIEBEL', 16);
INSERT INTO municipality(municipality_id, name, department_id) VALUES (181, 'THIOMBY', 16);
INSERT INTO municipality(municipality_id, name, department_id) VALUES (182, 'GANDIAYE', 16);
INSERT INTO municipality(municipality_id, name, department_id) VALUES (183, 'SIBASSOR', 16);

-- create municipality for NIORO department
INSERT INTO municipality(municipality_id, name, department_id) VALUES (184, 'NIORO DU RIP', 17);
INSERT INTO municipality(municipality_id, name, department_id) VALUES (185, 'KAYEMOR', 17);
INSERT INTO municipality(municipality_id, name, department_id) VALUES (186, 'MEDINA-SABAKH', 17);
INSERT INTO municipality(municipality_id, name, department_id) VALUES (187, 'NGAYENE', 17);
INSERT INTO municipality(municipality_id, name, department_id) VALUES (188, 'GAINTE KAYE', 17);
INSERT INTO municipality(municipality_id, name, department_id) VALUES (189, 'PAOSKOTO', 17);
INSERT INTO municipality(municipality_id, name, department_id) VALUES (190, 'POROKHANE', 17);
INSERT INTO municipality(municipality_id, name, department_id) VALUES (191, 'TAÏBA NIASSENE', 17);
INSERT INTO municipality(municipality_id, name, department_id) VALUES (192, 'DABALY', 17);
INSERT INTO municipality(municipality_id, name, department_id) VALUES (193, 'DAROU SALAM', 17);
INSERT INTO municipality(municipality_id, name, department_id) VALUES (194, 'KEUR MABA DIAKHOU', 17);
INSERT INTO municipality(municipality_id, name, department_id) VALUES (195, 'NDRAME ESCALE', 17);
INSERT INTO municipality(municipality_id, name, department_id) VALUES (196, 'WACK NGOUNA', 17);
INSERT INTO municipality(municipality_id, name, department_id) VALUES (197, 'KEUR MANDONGO', 17);
INSERT INTO municipality(municipality_id, name, department_id) VALUES (198, 'KEUR MADIABEL', 17);

-- create municipality for GUINGUINEO department
INSERT INTO municipality(municipality_id, name, department_id) VALUES (199, 'GUINGUINEO', 18);
INSERT INTO municipality(municipality_id, name, department_id) VALUES (200, 'MBADAKHOUNE', 18);
INSERT INTO municipality(municipality_id, name, department_id) VALUES (201, 'NDIAGO', 18);
INSERT INTO municipality(municipality_id, name, department_id) VALUES (202, 'NGATHIE NAOUDE', 18);
INSERT INTO municipality(municipality_id, name, department_id) VALUES (203, 'KHELCOM BIRAME', 18);
INSERT INTO municipality(municipality_id, name, department_id) VALUES (204, 'FASS', 18);
INSERT INTO municipality(municipality_id, name, department_id) VALUES (205, 'GAGNICK', 18);
INSERT INTO municipality(municipality_id, name, department_id) VALUES (206, 'NGUELOU', 18);
INSERT INTO municipality(municipality_id, name, department_id) VALUES (207, 'OUROUR', 18);
INSERT INTO municipality(municipality_id, name, department_id) VALUES (208, 'DARA MBOSS', 18);
INSERT INTO municipality(municipality_id, name, department_id) VALUES (209, 'PANAL OUOLOF', 18);
INSERT INTO municipality(municipality_id, name, department_id) VALUES (211, 'MBOSS', 18);

-- Create department KEDOUGOU region
INSERT INTO department(department_id, name, region_id) VALUES (19, 'KEDOUGOU', 6);
INSERT INTO department(department_id, name, region_id) VALUES (20, 'SALEMATA', 6);
INSERT INTO department(department_id, name, region_id) VALUES (21, 'SARAYA', 6);

-- create municipality for KEDOUGOU department
INSERT INTO municipality(municipality_id, name, department_id) VALUES (212, 'KEDOUGOU', 19);
INSERT INTO municipality(municipality_id, name, department_id) VALUES (213, 'BANDAFASSI', 19);
INSERT INTO municipality(municipality_id, name, department_id) VALUES (214, 'TOMBORONKOTO', 19);
INSERT INTO municipality(municipality_id, name, department_id) VALUES (215, 'DINDIFELO', 19);
INSERT INTO municipality(municipality_id, name, department_id) VALUES (216, 'NINEFECHA', 19);
INSERT INTO municipality(municipality_id, name, department_id) VALUES (217, 'DIMBOLI', 19);
INSERT INTO municipality(municipality_id, name, department_id) VALUES (218, 'FONGOLEMBI', 19);

-- create municipality for SALEMATA department
INSERT INTO municipality(municipality_id, name, department_id) VALUES (219, 'SALEMATA', 20);
INSERT INTO municipality(municipality_id, name, department_id) VALUES (220, 'DAKATELI', 20);
INSERT INTO municipality(municipality_id, name, department_id) VALUES (221, 'KEVOYE', 20);
INSERT INTO municipality(municipality_id, name, department_id) VALUES (222, 'DAR SALAM', 20);
INSERT INTO municipality(municipality_id, name, department_id) VALUES (223, 'ETHIOLO', 20);
INSERT INTO municipality(municipality_id, name, department_id) VALUES (224, 'OUBADJI', 20);

-- create municipality for SARAYA department
INSERT INTO municipality(municipality_id, name, department_id) VALUES (225, 'SARAYA', 21);
INSERT INTO municipality(municipality_id, name, department_id) VALUES (226, 'MEDINA BAFFE', 21);
INSERT INTO municipality(municipality_id, name, department_id) VALUES (227, 'BEMBOU', 21);
INSERT INTO municipality(municipality_id, name, department_id) VALUES (228, 'KHOSSANTO', 21);
INSERT INTO municipality(municipality_id, name, department_id) VALUES (229, 'MISSIRAH SIRIMANA', 21);
INSERT INTO municipality(municipality_id, name, department_id) VALUES (230, 'SABODALA', 21);

-- Create department LOUGA region
INSERT INTO department(department_id, name, region_id) VALUES (22, 'KEBEMER', 7);
INSERT INTO department(department_id, name, region_id) VALUES (23, 'LINGUERE', 7);
INSERT INTO department(department_id, name, region_id) VALUES (24, 'LOUGA', 7);

-- create municipality for KEBEMER department
INSERT INTO municipality(municipality_id, name, department_id) VALUES (231, 'KEBEMER', 22);
INSERT INTO municipality(municipality_id, name, department_id) VALUES (232, 'DAROU MARNANE', 22);
INSERT INTO municipality(municipality_id, name, department_id) VALUES (233, 'DAROU MOUSTY', 22);
INSERT INTO municipality(municipality_id, name, department_id) VALUES (234, 'MBADIANE', 22);
INSERT INTO municipality(municipality_id, name, department_id) VALUES (235, 'NDOYENE', 22);
INSERT INTO municipality(municipality_id, name, department_id) VALUES (236, 'SAM YABAL', 22);
INSERT INTO municipality(municipality_id, name, department_id) VALUES (237, 'TOUBA MERINA', 22);
INSERT INTO municipality(municipality_id, name, department_id) VALUES (238, 'MBACKE CADIOR', 22);
INSERT INTO municipality(municipality_id, name, department_id) VALUES (239, 'BADEGNE OUOLOF', 22);
INSERT INTO municipality(municipality_id, name, department_id) VALUES (240, 'DIOKOUL DIAWRIGNE', 22);
INSERT INTO municipality(municipality_id, name, department_id) VALUES (241, 'KAB GAYE', 22);
INSERT INTO municipality(municipality_id, name, department_id) VALUES (242, 'NDANDE', 22);
INSERT INTO municipality(municipality_id, name, department_id) VALUES (243, 'THIEPPE', 22);
INSERT INTO municipality(municipality_id, name, department_id) VALUES (244, 'GUEOUL', 22);
INSERT INTO municipality(municipality_id, name, department_id) VALUES (245, 'KANENE NDIOB', 22);
INSERT INTO municipality(municipality_id, name, department_id) VALUES (246, 'LORO', 22);
INSERT INTO municipality(municipality_id, name, department_id) VALUES (247, 'SAGATTA GUETH', 22);
INSERT INTO municipality(municipality_id, name, department_id) VALUES (248, 'THIOLOM FALL', 22);
INSERT INTO municipality(municipality_id, name, department_id) VALUES (249, 'NGOURANE OUOLOF', 22);

-- create municipality for LINGUERE department
INSERT INTO municipality(municipality_id, name, department_id) VALUES (250, 'LINGUERE', 23);
INSERT INTO municipality(municipality_id, name, department_id) VALUES (251, 'DAHRA', 23);
INSERT INTO municipality(municipality_id, name, department_id) VALUES (252, 'BARKEDJI', 23);
INSERT INTO municipality(municipality_id, name, department_id) VALUES (253, 'GASSANE', 23);
INSERT INTO municipality(municipality_id, name, department_id) VALUES (254, 'THIARGNY', 23);
INSERT INTO municipality(municipality_id, name, department_id) VALUES (255, 'THIEL', 23);
INSERT INTO municipality(municipality_id, name, department_id) VALUES (256, 'DODJI', 23);
INSERT INTO municipality(municipality_id, name, department_id) VALUES (257, 'LABGAR', 23);
INSERT INTO municipality(municipality_id, name, department_id) VALUES (258, 'OUARKHOH', 23);
INSERT INTO municipality(municipality_id, name, department_id) VALUES (259, 'KAMB', 23);
INSERT INTO municipality(municipality_id, name, department_id) VALUES (260, 'MBOULA', 23);
INSERT INTO municipality(municipality_id, name, department_id) VALUES (261, 'TESSEKRE FORAGE', 23);
INSERT INTO municipality(municipality_id, name, department_id) VALUES (262, 'YANG YANG', 23);
INSERT INTO municipality(municipality_id, name, department_id) VALUES (263, 'MBEULEUKHE', 23);
INSERT INTO municipality(municipality_id, name, department_id) VALUES (264, 'BOULAL', 23);
INSERT INTO municipality(municipality_id, name, department_id) VALUES (265, 'DEALI', 23);
INSERT INTO municipality(municipality_id, name, department_id) VALUES (266, 'SAGATTA DJOLOF', 23);
INSERT INTO municipality(municipality_id, name, department_id) VALUES (267, 'THIAMENE DJOLOF', 23);
INSERT INTO municipality(municipality_id, name, department_id) VALUES (268, 'AFFE DJOLOFF', 23);

-- create municipality for LOUGA department
INSERT INTO municipality(municipality_id, name, department_id) VALUES (269, 'LOUGA', 24);
INSERT INTO municipality(municipality_id, name, department_id) VALUES (270, 'COKI', 24);
INSERT INTO municipality(municipality_id, name, department_id) VALUES (271, 'PETE OUARACK', 24);
INSERT INTO municipality(municipality_id, name, department_id) VALUES (272, 'THIAMENE CAYOR', 24);
INSERT INTO municipality(municipality_id, name, department_id) VALUES (273, 'GUET ARDO', 24);
INSERT INTO municipality(municipality_id, name, department_id) VALUES (274, 'NDIAGNE', 24);
INSERT INTO municipality(municipality_id, name, department_id) VALUES (275, 'GANDE', 24);
INSERT INTO municipality(municipality_id, name, department_id) VALUES (276, 'KEUR MOMAR SARR', 24);
INSERT INTO municipality(municipality_id, name, department_id) VALUES (277, 'NGUER MALAL', 24);
INSERT INTO municipality(municipality_id, name, department_id) VALUES (278, 'SYER', 24);
INSERT INTO municipality(municipality_id, name, department_id) VALUES (279, 'KELLE GUEYE', 24);
INSERT INTO municipality(municipality_id, name, department_id) VALUES (280, 'MBEDIENE', 24);
INSERT INTO municipality(municipality_id, name, department_id) VALUES (281, 'NGUIDILE', 24);
INSERT INTO municipality(municipality_id, name, department_id) VALUES (282, 'NIOMRE', 24);
INSERT INTO municipality(municipality_id, name, department_id) VALUES (283, 'LEONA', 24);
INSERT INTO municipality(municipality_id, name, department_id) VALUES (284, 'NGUEUNE SARR', 24);
INSERT INTO municipality(municipality_id, name, department_id) VALUES (285, 'SAKAL', 24);

-- Create department MATAM region
INSERT INTO department(department_id, name, region_id) VALUES (25, 'MATAM', 8);
INSERT INTO department(department_id, name, region_id) VALUES (26, 'KANEL', 8);
INSERT INTO department(department_id, name, region_id) VALUES (27, 'RANEROU FERLO', 8);

-- create municipality for MATAM department
INSERT INTO municipality(municipality_id, name, department_id) VALUES (286, 'MATAM', 25);
INSERT INTO municipality(municipality_id, name, department_id) VALUES (287, 'OUROSSOGUI', 25);
INSERT INTO municipality(municipality_id, name, department_id) VALUES (288, 'AGNAM-CIVOL', 25);
INSERT INTO municipality(municipality_id, name, department_id) VALUES (289, 'OREFONDE', 25);
INSERT INTO municipality(municipality_id, name, department_id) VALUES (290, 'DABIA', 25);
INSERT INTO municipality(municipality_id, name, department_id) VALUES (291, 'NGUIDILOGNE', 25);
INSERT INTO municipality(municipality_id, name, department_id) VALUES (292, 'THILOGNE', 25);
INSERT INTO municipality(municipality_id, name, department_id) VALUES (293, 'BOKIDIAWE', 25);
INSERT INTO municipality(municipality_id, name, department_id) VALUES (294, 'NABADJI-CIVOL', 25);
INSERT INTO municipality(municipality_id, name, department_id) VALUES (295, 'OGO', 25);

-- create municipality for KANEL department
INSERT INTO municipality(municipality_id, name, department_id) VALUES (296, 'KANEL', 26);
INSERT INTO municipality(municipality_id, name, department_id) VALUES (297, 'BOKILADJI', 26);
INSERT INTO municipality(municipality_id, name, department_id) VALUES (298, 'ORKADIERE', 26);
INSERT INTO municipality(municipality_id, name, department_id) VALUES (299, 'AOURE', 26);
INSERT INTO municipality(municipality_id, name, department_id) VALUES (300, 'DEMBANCANE', 26);
INSERT INTO municipality(municipality_id, name, department_id) VALUES (301, 'ODOBERE', 26);
INSERT INTO municipality(municipality_id, name, department_id) VALUES (302, 'SEMME', 26);
INSERT INTO municipality(municipality_id, name, department_id) VALUES (303, 'WAOUNDE', 26);
INSERT INTO municipality(municipality_id, name, department_id) VALUES (304, 'NDENDORY', 26);
INSERT INTO municipality(municipality_id, name, department_id) VALUES (305, 'OURO SIDY', 26);
INSERT INTO municipality(municipality_id, name, department_id) VALUES (306, 'HAMADY OUNARE', 26);
INSERT INTO municipality(municipality_id, name, department_id) VALUES (307, 'SINTHIOU BAMANBE-BANADJI', 26);

-- create municipality for RANEROU FERLO department
INSERT INTO municipality(municipality_id, name, department_id) VALUES (308, 'RANEROU', 27);
INSERT INTO municipality(municipality_id, name, department_id) VALUES (309, 'LOUGRE-THIOLY', 27);
INSERT INTO municipality(municipality_id, name, department_id) VALUES (310, 'VELINGARA', 27);
INSERT INTO municipality(municipality_id, name, department_id) VALUES (311, 'OUDALAYE', 27);

-- Create department SAINT LOUIS region
INSERT INTO department(department_id, name, region_id) VALUES (28, 'DAGANA', 9);
INSERT INTO department(department_id, name, region_id) VALUES (29, 'PODOR', 9);
INSERT INTO department(department_id, name, region_id) VALUES (30, 'SAINT LOUIS', 9);

-- create municipality for DAGANA department
INSERT INTO municipality(municipality_id, name, department_id) VALUES (312, 'DAGANA', 28);
INSERT INTO municipality(municipality_id, name, department_id) VALUES (313, 'RICHARD-TOLL', 28);
INSERT INTO municipality(municipality_id, name, department_id) VALUES (314, 'MBANE', 28);
INSERT INTO municipality(municipality_id, name, department_id) VALUES (315, 'BOKHOL', 28);
INSERT INTO municipality(municipality_id, name, department_id) VALUES (316, 'GAE', 28);
INSERT INTO municipality(municipality_id, name, department_id) VALUES (317, 'NDOMBO SANDJIRY', 28);
INSERT INTO municipality(municipality_id, name, department_id) VALUES (318, 'DIAMA', 28);
INSERT INTO municipality(municipality_id, name, department_id) VALUES (319, 'NGNITH', 28);
INSERT INTO municipality(municipality_id, name, department_id) VALUES (320, 'RONKH', 28);
INSERT INTO municipality(municipality_id, name, department_id) VALUES (321, 'ROSS-BETHIO', 28);
INSERT INTO municipality(municipality_id, name, department_id) VALUES (322, 'ROSSO-SENEGAL', 28);

-- create municipality for PODOR department
INSERT INTO municipality(municipality_id, name, department_id) VALUES (323, 'PODOR', 29);
INSERT INTO municipality(municipality_id, name, department_id) VALUES (324, 'NDIOUM', 29);
INSERT INTO municipality(municipality_id, name, department_id) VALUES (325, 'MEDINA NDIATHBE', 29);
INSERT INTO municipality(municipality_id, name, department_id) VALUES (326, 'DOUNGA-LAO', 29);
INSERT INTO municipality(municipality_id, name, department_id) VALUES (327, 'MERY', 29);
INSERT INTO municipality(municipality_id, name, department_id) VALUES (328, 'AERE LAO', 29);
INSERT INTO municipality(municipality_id, name, department_id) VALUES (329, 'GOLLERE', 29);
INSERT INTO municipality(municipality_id, name, department_id) VALUES (330, 'MBOUMBA', 29);
INSERT INTO municipality(municipality_id, name, department_id) VALUES (331, 'WALALDE', 29);
INSERT INTO municipality(municipality_id, name, department_id) VALUES (332, 'BOKE DIALLOUBE', 29);
INSERT INTO municipality(municipality_id, name, department_id) VALUES (333, 'MBOLO BIRANE', 29);
INSERT INTO municipality(municipality_id, name, department_id) VALUES (334, 'GALOYA TOUCOULEUR', 29);
INSERT INTO municipality(municipality_id, name, department_id) VALUES (335, 'PETE', 29);
INSERT INTO municipality(municipality_id, name, department_id) VALUES (336, 'FANAYE', 29);
INSERT INTO municipality(municipality_id, name, department_id) VALUES (337, 'NDIAYENE PENDAO', 29);
INSERT INTO municipality(municipality_id, name, department_id) VALUES (338, 'NDIANDANE', 29);
INSERT INTO municipality(municipality_id, name, department_id) VALUES (339, 'DODEL', 29);
INSERT INTO municipality(municipality_id, name, department_id) VALUES (340, 'GAMADJI SARE', 29);
INSERT INTO municipality(municipality_id, name, department_id) VALUES (341, 'GUEDE VILLAGE', 29);
INSERT INTO municipality(municipality_id, name, department_id) VALUES (342, 'BODE LAO', 29);
INSERT INTO municipality(municipality_id, name, department_id) VALUES (343, 'DEMETTE', 29);
INSERT INTO municipality(municipality_id, name, department_id) VALUES (344, 'GUEDE CHANTIER', 29);

-- create municipality for PODOR department
INSERT INTO municipality(municipality_id, name, department_id) VALUES (345, 'SAINT LOUIS', 30);
INSERT INTO municipality(municipality_id, name, department_id) VALUES (346, 'GANDON', 30);
INSERT INTO municipality(municipality_id, name, department_id) VALUES (347, 'FASS NGOM', 30);
INSERT INTO municipality(municipality_id, name, department_id) VALUES (348, 'N''DIEBENE', 30);
INSERT INTO municipality(municipality_id, name, department_id) VALUES (349, 'M''PAL', 30);

-- Create department TAMBACOUNDA region
INSERT INTO department(department_id, name, region_id) VALUES (31, 'BAKEL', 10);
INSERT INTO department(department_id, name, region_id) VALUES (32, 'TAMBACOUNDA', 10);
INSERT INTO department(department_id, name, region_id) VALUES (33, 'GOUDIRY', 10);
INSERT INTO department(department_id, name, region_id) VALUES (34, 'KOUMPENTOUM', 10);

-- create municipality for BAKEL department
INSERT INTO municipality(municipality_id, name, department_id) VALUES (350, 'BAKEL', 31);
INSERT INTO municipality(municipality_id, name, department_id) VALUES (351, 'GATHIARY', 31);
INSERT INTO municipality(municipality_id, name, department_id) VALUES (352, 'MADINA FOULBE', 31);
INSERT INTO municipality(municipality_id, name, department_id) VALUES (353, 'SADATOU', 31);
INSERT INTO municipality(municipality_id, name, department_id) VALUES (354, 'TOUMBOURA', 31);
INSERT INTO municipality(municipality_id, name, department_id) VALUES (355, 'BELE', 31);
INSERT INTO municipality(municipality_id, name, department_id) VALUES (356, 'SINTHIOU-FISSA', 31);
INSERT INTO municipality(municipality_id, name, department_id) VALUES (357, 'KIDIRA', 31);
INSERT INTO municipality(municipality_id, name, department_id) VALUES (358, 'BALLOU', 31);
INSERT INTO municipality(municipality_id, name, department_id) VALUES (359, 'GABOU', 31);
INSERT INTO municipality(municipality_id, name, department_id) VALUES (360, 'MOUDERY', 31);
INSERT INTO municipality(municipality_id, name, department_id) VALUES (361, 'DIAWARA', 31);

-- create municipality for TAMBACOUNDA department
INSERT INTO municipality(municipality_id, name, department_id) VALUES (362, 'TAMBACOUNDA', 32);
INSERT INTO municipality(municipality_id, name, department_id) VALUES (363, 'KOUSSANAR', 32);
INSERT INTO municipality(municipality_id, name, department_id) VALUES (364, 'SINTHIOU MALEM', 32);
INSERT INTO municipality(municipality_id, name, department_id) VALUES (365, 'MAKACOULIBATANG', 32);
INSERT INTO municipality(municipality_id, name, department_id) VALUES (366, 'N''DOGA BABACAR', 32);
INSERT INTO municipality(municipality_id, name, department_id) VALUES (367, 'NIANI TOUCOULEUR', 32);
INSERT INTO municipality(municipality_id, name, department_id) VALUES (368, 'DIALACOTO', 32);
INSERT INTO municipality(municipality_id, name, department_id) VALUES (369, 'MISSIRAH', 32);
INSERT INTO municipality(municipality_id, name, department_id) VALUES (370, 'NETTE BOULOU', 32);

-- create municipality for GOUDIRY department
INSERT INTO municipality(municipality_id, name, department_id) VALUES (371, 'GOUDIRY', 33);
INSERT INTO municipality(municipality_id, name, department_id) VALUES (372, 'BALA', 33);
INSERT INTO municipality(municipality_id, name, department_id) VALUES (373, 'GOUMBAYEL', 33);
INSERT INTO municipality(municipality_id, name, department_id) VALUES (374, 'KOAR', 33);
INSERT INTO municipality(municipality_id, name, department_id) VALUES (375, 'DOUGUE', 33);
INSERT INTO municipality(municipality_id, name, department_id) VALUES (376, 'BOYNGUEL BAMBA', 33);
INSERT INTO municipality(municipality_id, name, department_id) VALUES (377, 'KOUSSAN', 33);
INSERT INTO municipality(municipality_id, name, department_id) VALUES (378, 'SINTHIOU MAMADOU BOUBOU', 33);
INSERT INTO municipality(municipality_id, name, department_id) VALUES (379, 'BANI ISRAEL', 33);
INSERT INTO municipality(municipality_id, name, department_id) VALUES (380, 'BOUTOUCOUFARA', 33);
INSERT INTO municipality(municipality_id, name, department_id) VALUES (381, 'DIANKE MAKHA', 33);
INSERT INTO municipality(municipality_id, name, department_id) VALUES (382, 'KOMOTI', 33);
INSERT INTO municipality(municipality_id, name, department_id) VALUES (383, 'KOULOR', 33);
INSERT INTO municipality(municipality_id, name, department_id) VALUES (384, 'SINTHIOU BOCAR ALI', 33);
INSERT INTO municipality(municipality_id, name, department_id) VALUES (385, 'KOTHIARY', 33);

-- create municipality for KOUMPENTOUM department
INSERT INTO municipality(municipality_id, name, department_id) VALUES (386, 'KOUMPENTOUM', 34);
INSERT INTO municipality(municipality_id, name, department_id) VALUES (387, 'BAMBA THIALENE', 34);
INSERT INTO municipality(municipality_id, name, department_id) VALUES (388, 'KAHENE', 34);
INSERT INTO municipality(municipality_id, name, department_id) VALUES (389, 'MERETO', 34);
INSERT INTO municipality(municipality_id, name, department_id) VALUES (390, 'N''DAME ', 34);
INSERT INTO municipality(municipality_id, name, department_id) VALUES (391, 'KOUTHIA GAYDI', 34);
INSERT INTO municipality(municipality_id, name, department_id) VALUES (392, 'KOUTHIABA WOLOF', 34);
INSERT INTO municipality(municipality_id, name, department_id) VALUES (393, 'PASS KOTO', 34);
INSERT INTO municipality(municipality_id, name, department_id) VALUES (394, 'PAYAR', 34);
INSERT INTO municipality(municipality_id, name, department_id) VALUES (395, 'MALEM NIANI', 34);

-- Create department THIÈS region
INSERT INTO department(department_id, name, region_id) VALUES (35, 'M''BOUR', 11);
INSERT INTO department(department_id, name, region_id) VALUES (36, 'THIES', 11);
INSERT INTO department(department_id, name, region_id) VALUES (37, 'TIVAOUANE', 11);

-- create municipality for M’BOUR department
INSERT INTO municipality(municipality_id, name, department_id) VALUES (396, 'JOAL- FADIOUTH', 35);
INSERT INTO municipality(municipality_id, name, department_id) VALUES (397, 'M''BOUR', 35);
INSERT INTO municipality(municipality_id, name, department_id) VALUES (398, 'FISSEL', 35);
INSERT INTO municipality(municipality_id, name, department_id) VALUES (399, 'N''DIAGANIAO ', 35);
INSERT INTO municipality(municipality_id, name, department_id) VALUES (400, 'N''GUENIENE ', 35);
INSERT INTO municipality(municipality_id, name, department_id) VALUES (401, 'SANDIARA', 35);
INSERT INTO municipality(municipality_id, name, department_id) VALUES (402, 'SESSENE', 35);
INSERT INTO municipality(municipality_id, name, department_id) VALUES (403, 'THIADIAYE', 35);
INSERT INTO municipality(municipality_id, name, department_id) VALUES (404, 'MALICOUNDA', 35);
INSERT INTO municipality(municipality_id, name, department_id) VALUES (405, 'DIASS', 35);
INSERT INTO municipality(municipality_id, name, department_id) VALUES (406, 'SINDIA', 35);
INSERT INTO municipality(municipality_id, name, department_id) VALUES (407, 'NGUEKOKH', 35);
INSERT INTO municipality(municipality_id, name, department_id) VALUES (408, 'N''GAPAROU', 35);
INSERT INTO municipality(municipality_id, name, department_id) VALUES (409, 'POPENGUINE', 35);
INSERT INTO municipality(municipality_id, name, department_id) VALUES (410, 'SALY PORTUDAL', 35);
INSERT INTO municipality(municipality_id, name, department_id) VALUES (411, 'SOMONE', 35);

-- create municipality for THIES department
INSERT INTO municipality(municipality_id, name, department_id) VALUES (412, 'THIES NORD', 36);
INSERT INTO municipality(municipality_id, name, department_id) VALUES (413, 'THIES EST', 36);
INSERT INTO municipality(municipality_id, name, department_id) VALUES (414, 'THIÈS OUEST', 36);
INSERT INTO municipality(municipality_id, name, department_id) VALUES (415, 'KHOMBOLE', 36);
INSERT INTO municipality(municipality_id, name, department_id) VALUES (416, 'POUT', 36);
INSERT INTO municipality(municipality_id, name, department_id) VALUES (417, 'NOTTO', 36);
INSERT INTO municipality(municipality_id, name, department_id) VALUES (418, 'TASSETTE', 36);
INSERT INTO municipality(municipality_id, name, department_id) VALUES (419, 'N''DIEYENE SIRAKH', 36);
INSERT INTO municipality(municipality_id, name, department_id) VALUES (420, 'N''GOUNDIANE ', 36);
INSERT INTO municipality(municipality_id, name, department_id) VALUES (421, 'THIENABA', 36);
INSERT INTO municipality(municipality_id, name, department_id) VALUES (422, 'TOUBA TOUL', 36);
INSERT INTO municipality(municipality_id, name, department_id) VALUES (423, 'DIENDER GUEDJI', 36);
INSERT INTO municipality(municipality_id, name, department_id) VALUES (424, 'FANDENE', 36);
INSERT INTO municipality(municipality_id, name, department_id) VALUES (425, 'KEUR MOUSSA', 36);
INSERT INTO municipality(municipality_id, name, department_id) VALUES (426, 'CAYAR', 36);

-- create municipality for TIVAOUANE department
INSERT INTO municipality(municipality_id, name, department_id) VALUES (427, 'MEKHE', 37);
INSERT INTO municipality(municipality_id, name, department_id) VALUES (428, 'TIVAOUANE', 37);
INSERT INTO municipality(municipality_id, name, department_id) VALUES (429, 'MEOUANE', 37);
INSERT INTO municipality(municipality_id, name, department_id) VALUES (430, 'TAIBA N''DIAYE', 37);
INSERT INTO municipality(municipality_id, name, department_id) VALUES (431, 'DAROU KHOUDOSS', 37);
INSERT INTO municipality(municipality_id, name, department_id) VALUES (432, 'M''BORO', 37);
INSERT INTO municipality(municipality_id, name, department_id) VALUES (433, 'KOUL', 37);
INSERT INTO municipality(municipality_id, name, department_id) VALUES (434, 'MERINA DAKHAR', 37);
INSERT INTO municipality(municipality_id, name, department_id) VALUES (435, 'PEKESSE', 37);
INSERT INTO municipality(municipality_id, name, department_id) VALUES (436, 'M''BAYENE', 37);
INSERT INTO municipality(municipality_id, name, department_id) VALUES (437, 'N''GANDIOUF', 37);
INSERT INTO municipality(municipality_id, name, department_id) VALUES (438, 'NIAKHENE', 37);
INSERT INTO municipality(municipality_id, name, department_id) VALUES (439, 'THILMAKHA', 37);
INSERT INTO municipality(municipality_id, name, department_id) VALUES (440, 'CHERIF LÖ', 37);
INSERT INTO municipality(municipality_id, name, department_id) VALUES (441, 'MONT - ROLLAND', 37);
INSERT INTO municipality(municipality_id, name, department_id) VALUES (442, 'NOTTO GOUYE DIAMA', 37);
INSERT INTO municipality(municipality_id, name, department_id) VALUES (443, 'PIRE GOUREYE', 37);
INSERT INTO municipality(municipality_id, name, department_id) VALUES (444, 'PAMBAL', 37);

-- Create department ZIGUINCHOR region
INSERT INTO department(department_id, name, region_id) VALUES (38, 'BIGNONA', 12);
INSERT INTO department(department_id, name, region_id) VALUES (39, 'OUSSOUYE', 12);
INSERT INTO department(department_id, name, region_id) VALUES (40, 'ZIGUINCHOR', 12);

-- create municipality for BIGNONA department
INSERT INTO municipality(municipality_id, name, department_id) VALUES (445, 'COM. BIGNONA', 38);
INSERT INTO municipality(municipality_id, name, department_id) VALUES (446, 'THIONCK-ESSYL', 38);
INSERT INTO municipality(municipality_id, name, department_id) VALUES (447, 'DJIBIDIONE', 38);
INSERT INTO municipality(municipality_id, name, department_id) VALUES (448, 'OULAMPANE', 38);
INSERT INTO municipality(municipality_id, name, department_id) VALUES (449, 'SINDIAN', 38);
INSERT INTO municipality(municipality_id, name, department_id) VALUES (450, 'SUELLE', 38);
INSERT INTO municipality(municipality_id, name, department_id) VALUES (451, 'BALINGORE', 38);
INSERT INTO municipality(municipality_id, name, department_id) VALUES (452, 'DIEGOUNE', 38);
INSERT INTO municipality(municipality_id, name, department_id) VALUES (453, 'KARTHIACK', 38);
INSERT INTO municipality(municipality_id, name, department_id) VALUES (454, 'MANGAGOULACK', 38);
INSERT INTO municipality(municipality_id, name, department_id) VALUES (455, 'MLOMP', 38);
INSERT INTO municipality(municipality_id, name, department_id) VALUES (456, 'COUBALAN', 38);
INSERT INTO municipality(municipality_id, name, department_id) VALUES (457, 'NIAMONE', 38);
INSERT INTO municipality(municipality_id, name, department_id) VALUES (458, 'OUONCK', 38);
INSERT INTO municipality(municipality_id, name, department_id) VALUES (459, 'TENGHORY', 38);
INSERT INTO municipality(municipality_id, name, department_id) VALUES (460, 'DJINAKI', 38);
INSERT INTO municipality(municipality_id, name, department_id) VALUES (461, 'KAFOUNTINE', 38);
INSERT INTO municipality(municipality_id, name, department_id) VALUES (462, 'KATABAI', 38);
INSERT INTO municipality(municipality_id, name, department_id) VALUES (463, 'DIOULOULOU', 38);

-- create municipality for OUSSOUYE department
INSERT INTO municipality(municipality_id, name, department_id) VALUES (464, 'OUSSOUYE', 39);
INSERT INTO municipality(municipality_id, name, department_id) VALUES (465, 'DJEMBERING', 39);
INSERT INTO municipality(municipality_id, name, department_id) VALUES (466, 'SANTHIABA MANJACQUE', 39);
INSERT INTO municipality(municipality_id, name, department_id) VALUES (467, 'MLOMP', 39);
INSERT INTO municipality(municipality_id, name, department_id) VALUES (468, 'OUKOUT', 39);

-- create municipality for ZIGUINCHOR department

INSERT INTO municipality(municipality_id, name, department_id) VALUES (469, ' ZIGUINCHOR', 40);
INSERT INTO municipality(municipality_id, name, department_id) VALUES (470, 'ADEANE', 40);
INSERT INTO municipality(municipality_id, name, department_id) VALUES (471, 'BOUTOUPA CAMARACOUNDA', 40);
INSERT INTO municipality(municipality_id, name, department_id) VALUES (472, 'NIAGUIS', 40);
INSERT INTO municipality(municipality_id, name, department_id) VALUES (473, 'ENAMPORE', 40);
INSERT INTO municipality(municipality_id, name, department_id) VALUES (474, 'NYASSIA', 40);

-- Create department KOLDA region
INSERT INTO department(department_id, name, region_id) VALUES (41, 'KOLDA', 13);
INSERT INTO department(department_id, name, region_id) VALUES (42, 'VELINGARA', 13);
INSERT INTO department(department_id, name, region_id) VALUES (43, 'MEDINA YORO FOULAH', 13);

-- create municipality for KOLDA department
INSERT INTO municipality(municipality_id, name, department_id) VALUES (475, 'KOLDA', 41);
INSERT INTO municipality(municipality_id, name, department_id) VALUES (476, 'DIOULACOLON', 41);
INSERT INTO municipality(municipality_id, name, department_id) VALUES (477, 'MEDINA EL HADJI', 41);
INSERT INTO municipality(municipality_id, name, department_id) VALUES (478, 'TANKANTO ESCALE', 41);
INSERT INTO municipality(municipality_id, name, department_id) VALUES (479, 'GUIRO YERO BOCAR', 41);
INSERT INTO municipality(municipality_id, name, department_id) VALUES (480, 'SALIKEGNE', 41);
INSERT INTO municipality(municipality_id, name, department_id) VALUES (481, 'SARE YOBA DIEGA', 41);
INSERT INTO municipality(municipality_id, name, department_id) VALUES (482, 'BAGADADJI', 41);
INSERT INTO municipality(municipality_id, name, department_id) VALUES (483, 'COUMBACARA', 41);
INSERT INTO municipality(municipality_id, name, department_id) VALUES (484, 'MAMPATIM', 41);
INSERT INTO municipality(municipality_id, name, department_id) VALUES (485, 'DIALAMBERE', 41);
INSERT INTO municipality(municipality_id, name, department_id) VALUES (486, 'MEDINA CHERIF', 41);
INSERT INTO municipality(municipality_id, name, department_id) VALUES (487, 'DABO', 41);
INSERT INTO municipality(municipality_id, name, department_id) VALUES (488, 'SARE BIDJI', 41);
INSERT INTO municipality(municipality_id, name, department_id) VALUES (489, 'THIETTY', 41);

-- create municipality for VELINGARA department
INSERT INTO municipality(municipality_id, name, department_id) VALUES (490, 'VELINGARA', 42);
INSERT INTO municipality(municipality_id, name, department_id) VALUES (491, 'BONCONTO', 42);
INSERT INTO municipality(municipality_id, name, department_id) VALUES (492, 'LINKERING', 42);
INSERT INTO municipality(municipality_id, name, department_id) VALUES (493, 'MEDINA GOUNASS', 42);
INSERT INTO municipality(municipality_id, name, department_id) VALUES (494, 'SINTHIANG KOUNDARA', 42);
INSERT INTO municipality(municipality_id, name, department_id) VALUES (495, 'OUASSADOU', 42);
INSERT INTO municipality(municipality_id, name, department_id) VALUES (496, 'PAROUMBA', 42);
INSERT INTO municipality(municipality_id, name, department_id) VALUES (497, 'PAKOUR', 42);
INSERT INTO municipality(municipality_id, name, department_id) VALUES (498, 'KANDIA', 42);
INSERT INTO municipality(municipality_id, name, department_id) VALUES (499, 'SARE COLY SALLE', 42);
INSERT INTO municipality(municipality_id, name, department_id) VALUES (500, 'NEMATABA', 42);
INSERT INTO municipality(municipality_id, name, department_id) VALUES (501, 'KANDIAYE', 42);
INSERT INTO municipality(municipality_id, name, department_id) VALUES (502, 'DIAOUBE', 42);
INSERT INTO municipality(municipality_id, name, department_id) VALUES (503, 'KABENDOU', 42);
INSERT INTO municipality(municipality_id, name, department_id) VALUES (504, 'KOUNKANE', 42);

-- create municipality for MEDINA YORO FOULAH department
INSERT INTO municipality(municipality_id, name, department_id) VALUES (505, 'MEDINA YORO FOULAH', 43);
INSERT INTO municipality(municipality_id, name, department_id) VALUES (506, 'MFAFACOUROU', 43);
INSERT INTO municipality(municipality_id, name, department_id) VALUES (507, 'BADION', 43);
INSERT INTO municipality(municipality_id, name, department_id) VALUES (508, 'NDORNA', 43);
INSERT INTO municipality(municipality_id, name, department_id) VALUES (509, 'BIGNARABE', 43);
INSERT INTO municipality(municipality_id, name, department_id) VALUES (510, 'BOUROUCO', 43);
INSERT INTO municipality(municipality_id, name, department_id) VALUES (511, 'KOULINTO', 43);
INSERT INTO municipality(municipality_id, name, department_id) VALUES (512, 'DINGUIRAYE', 43);
INSERT INTO municipality(municipality_id, name, department_id) VALUES (513, 'KEREWANE', 43);
INSERT INTO municipality(municipality_id, name, department_id) VALUES (514, 'NIAMING', 43);
INSERT INTO municipality(municipality_id, name, department_id) VALUES (515, 'PATA', 43);

-- Create department SEDHIOU region

INSERT INTO department(department_id, name, region_id) VALUES (44, 'SEDHIOU', 14);
INSERT INTO department(department_id, name, region_id) VALUES (45, 'BOUNKILING', 14);
INSERT INTO department(department_id, name, region_id) VALUES (46, 'GOUDOMP', 14);

-- create municipality for SEDHIOU department
INSERT INTO municipality(municipality_id, name, department_id) VALUES (516, 'SEDHIOU', 44);
INSERT INTO municipality(municipality_id, name, department_id) VALUES (517, 'MARSASSOUM', 44);
INSERT INTO municipality(municipality_id, name, department_id) VALUES (518, 'DIENDE', 44);
INSERT INTO municipality(municipality_id, name, department_id) VALUES (519, 'SAKAR', 44);
INSERT INTO municipality(municipality_id, name, department_id) VALUES (520, 'DIANNAH BA', 44);
INSERT INTO municipality(municipality_id, name, department_id) VALUES (521, 'KOUSSY', 44);
INSERT INTO municipality(municipality_id, name, department_id) VALUES (522, 'OUDOUCAR', 44);
INSERT INTO municipality(municipality_id, name, department_id) VALUES (523, 'SAMA KANTA PEULH', 44);
INSERT INTO municipality(municipality_id, name, department_id) VALUES (524, 'DIANAH MALARY', 44);
INSERT INTO municipality(municipality_id, name, department_id) VALUES (525, 'BENET - BIJINI', 44);
INSERT INTO municipality(municipality_id, name, department_id) VALUES (526, 'SANSAMBA', 44);
INSERT INTO municipality(municipality_id, name, department_id) VALUES (527, 'DJIBABOUYA', 44);
INSERT INTO municipality(municipality_id, name, department_id) VALUES (528, 'BAMBALI', 44);
INSERT INTO municipality(municipality_id, name, department_id) VALUES (529, 'DJIREDJI', 44);

-- create municipality for BOUNKILING department
INSERT INTO municipality(municipality_id, name, department_id) VALUES (530, 'BOUNKILING', 45);
INSERT INTO municipality(municipality_id, name, department_id) VALUES (531, 'BOGHAL', 45);
INSERT INTO municipality(municipality_id, name, department_id) VALUES (532, 'TANKON', 45);
INSERT INTO municipality(municipality_id, name, department_id) VALUES (533, 'DJINANY', 45);
INSERT INTO municipality(municipality_id, name, department_id) VALUES (534, 'NDIAMALATHIEL', 45);
INSERT INTO municipality(municipality_id, name, department_id) VALUES (535, 'NDIAMACOUTA', 45);
INSERT INTO municipality(municipality_id, name, department_id) VALUES (536, 'BONA', 45);
INSERT INTO municipality(municipality_id, name, department_id) VALUES (537, 'DIACOUNDA', 45);
INSERT INTO municipality(municipality_id, name, department_id) VALUES (538, 'INOR', 45);
INSERT INTO municipality(municipality_id, name, department_id) VALUES (539, 'KANDION MANGANA', 45);
INSERT INTO municipality(municipality_id, name, department_id) VALUES (540, 'DIAROUME', 45);
INSERT INTO municipality(municipality_id, name, department_id) VALUES (541, 'DIAMBATY', 45);
INSERT INTO municipality(municipality_id, name, department_id) VALUES (542, 'FAOUNE', 45);
INSERT INTO municipality(municipality_id, name, department_id) VALUES (543, 'MADINA WANDIFA', 45);

-- create municipality for GOUDOMP department
INSERT INTO municipality(municipality_id, name, department_id) VALUES (544, 'GOUDOMP', 46);
INSERT INTO municipality(municipality_id, name, department_id) VALUES (545, 'DJIBANAR', 46);
INSERT INTO municipality(municipality_id, name, department_id) VALUES (546, 'KAOUR', 46);
INSERT INTO municipality(municipality_id, name, department_id) VALUES (547, 'MANGAROUNGOU SANTO', 46);
INSERT INTO municipality(municipality_id, name, department_id) VALUES (548, 'SIMBADI BALANTE', 46);
INSERT INTO municipality(municipality_id, name, department_id) VALUES (549, 'YARANG BALANTE', 46);
INSERT INTO municipality(municipality_id, name, department_id) VALUES (550, 'DIATTACOUNDA', 46);
INSERT INTO municipality(municipality_id, name, department_id) VALUES (551, 'SAMINE', 46);
INSERT INTO municipality(municipality_id, name, department_id) VALUES (552, 'KARANTABA', 46);
INSERT INTO municipality(municipality_id, name, department_id) VALUES (553, 'KOLIBANTANG', 46);
INSERT INTO municipality(municipality_id, name, department_id) VALUES (554, 'NIAGHA', 46);
INSERT INTO municipality(municipality_id, name, department_id) VALUES (555, 'SIMBANDI BRASSOU', 46);
INSERT INTO municipality(municipality_id, name, department_id) VALUES (556, 'BAGHERE', 46);
INSERT INTO municipality(municipality_id, name, department_id) VALUES (557, 'DIOUBOUDOU', 46);
INSERT INTO municipality(municipality_id, name, department_id) VALUES (558, 'TANAFF', 46);
