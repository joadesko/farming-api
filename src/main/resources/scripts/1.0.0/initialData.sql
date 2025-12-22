-- Create Profile
INSERT INTO profile(profile_id, profile_code, profile_name) VALUES (1, 'DIRECTION_SUPER_ADMIN', 'DIRECTION_SUPER_ADMIN');
INSERT INTO profile(profile_id, profile_code, profile_name) VALUES (2, 'DIRECTION_ADMIN', 'DIRECTION_ADMIN');
INSERT INTO profile(profile_id, profile_code, profile_name) VALUES (3, 'SDDR_SUPER_ADMIN', 'SDDR_SUPER_ADMIN');
INSERT INTO profile(profile_id, profile_code, profile_name) VALUES (4, 'SDDR_ADMIN', 'SDDR_ADMIN');
INSERT INTO profile(profile_id, profile_code, profile_name) VALUES (5, 'DIRECTION_USER', 'DIRECTION_USER');
INSERT INTO profile(profile_id, profile_code, profile_name) VALUES (6, 'SDDR_USER', 'SDDR_USER');
INSERT INTO profile(profile_id, profile_code, profile_name) VALUES (7, 'SUPPLIER_COMPANY_ADMIN', 'SUPPLIER_COMPANY_ADMIN');
INSERT INTO profile(profile_id, profile_code, profile_name) VALUES (8, 'SUPPLIER_ADMIN', 'SUPPLIER_ADMIN');
INSERT INTO profile(profile_id, profile_code, profile_name) VALUES (9, 'SUPPLIER', 'SUPPLIER');
INSERT INTO profile(profile_id, profile_code, profile_name) VALUES (10, 'AGENT', 'AGENT');
INSERT INTO profile(profile_id, profile_code, profile_name) VALUES (11, 'PRODUCER', 'PRODUCER');

-- Create security function
INSERT INTO security_function(id, role) VALUES (nextval('security_function_id'), 'CREATE_SDDR');
INSERT INTO security_function(id, role) VALUES (nextval('security_function_id'), 'CREATE_DIRECTION_USER');
INSERT INTO security_function(id, role) VALUES (nextval('security_function_id'), 'CREATE_SDDR_USER');
INSERT INTO security_function(id, role) VALUES (nextval('security_function_id'), 'CREATE_AGENT');
INSERT INTO security_function(id, role) VALUES (nextval('security_function_id'), 'SUPPLIER');
INSERT INTO security_function(id, role) VALUES (nextval('security_function_id'), 'AGENT');
INSERT INTO security_function(id, role) VALUES (nextval('security_function_id'), 'PRODUCER');
INSERT INTO security_function(id, role) VALUES (nextval('security_function_id'), 'CREATE_SUPPLIER_COMPANY');
INSERT INTO security_function(id, role) VALUES (nextval('security_function_id'), 'CREATE_SUPPLIER');
INSERT INTO security_function(id, role) VALUES (nextval('security_function_id'), 'CREATE_COMPANY_SERVICE_POINT');
INSERT INTO security_function(id, role) VALUES (nextval('security_function_id'), 'CREATE_CAMPAIGN');
INSERT INTO security_function(id, role) VALUES (nextval('security_function_id'), 'PUBLISH_CAMPAIGN');
INSERT INTO security_function(id, role) VALUES (nextval('security_function_id'), 'ALLOCATE_FERTILIZER');
INSERT INTO security_function(id, role) VALUES (nextval('security_function_id'), 'VALIDATE_FERTILIZER_REQUEST');
INSERT INTO security_function(id, role) VALUES (nextval('security_function_id'), 'APPROVE_FERTILIZER_REQUEST');
INSERT INTO security_function(id, role) VALUES (nextval('security_function_id'), 'VIEW_STATISTICS');


-- Create DHORT direction
INSERT INTO direction(id, acronym, name)
VALUES (1, 'DHORT', 'DHORT');
-- Create DHORT Admin
INSERT INTO user_info(user_id, first_name, last_name, cni)
VALUES ('61a6697d0-d9ab-11ef-aebe-325096b39f48', 'DHORT', 'DHORT', '2-001-1234-56789');
-- Create direction user
INSERT INTO direction_user(user_id, direction_id)
VALUES ('61a6697d0-d9ab-11ef-aebe-325096b39f48', 1);

-- Create DHORT user profile
INSERT INTO user_profile(user_profile_id, user_id, profile_id) VALUES (nextval('user_profile_id'), '61a6697d0-d9ab-11ef-aebe-325096b39f48', 1);

-- Create DHORT user account
INSERT INTO account(account_id, username, user_id, password)
VALUES (nextval('account_id'), '(+221) 77-835-17-02', '61a6697d0-d9ab-11ef-aebe-325096b39f48', '$2a$12$nLVEj/1mg4bZdDjQPZ3Usux.sBAm2W5lh6y3.9Fnz5.Q3PWm18hyi');

-- Create DHORT user_profile_security_function
INSERT INTO user_profile_security_function(user_profile_id, security_function_id)
VALUES
    (1, 1),
    (1, 2),
    (1, 3),
    (1, 4),
    (1, 5),
    (1, 6),
    (1, 7),
    (1, 8),
    (1, 9),
    (1, 10),
    (1, 11),
    (1, 12),
    (1, 13),
    (1, 14),
    (1, 15),
    (1, 16);


-- Create agent type
INSERT INTO agent_type(id, name) VALUES (nextval('agent_type_id'), 'Interne');
INSERT INTO agent_type(id, name) VALUES (-100, 'Temporaire');

-- SDDR Data
INSERT INTO sddr(id, name, departments) VALUES (nextval('sddr_id'), 'SDDR-DAKAR', '[{"id": 1, "name": "DAKAR"},{"id": 2, "name": "PIKINE"},{"id": 3, "name": "RUFISQUE"},{"id": 4, "name": "GUÉDIAWAYE"}, {"id": 5, "name": "EUR MASSAR"}]');
INSERT INTO sddr(id, name, departments) VALUES (nextval('sddr_id'), 'SDDR-DIOURBEL', '[{"id": 6, "name": "BAMBEY"},{"id": 7, "name": "DIOURBEL"},{"id": 8, "name": "MBACKE"}]');
INSERT INTO sddr(id, name, departments) VALUES (nextval('sddr_id'), 'SDDR-FATICK', '[{"id": 9, "name": "FATICK"},{"id": 10, "name": "FOUNDIOUGNE"},{"id": 11, "name": "GOSSAS"}]');
INSERT INTO sddr(id, name, departments) VALUES (nextval('sddr_id'), 'SDDR-KAFFRINE', '[{"id": 12, "name": "KAFFRINE"},{"id": 13, "name": "BIRKELANE"},{"id": 14, "name": "KOUNGHEUL"},{"id": 15, "name": "MALEM HODDA"}]');
INSERT INTO sddr(id, name, departments) VALUES (nextval('sddr_id'), 'SDDR-KAOLACK', '[{"id": 16, "name": "KAOLACK"},{"id": 17, "name": "NIORO"},{"id": 18, "name": "GUINGUINEO"}]');
INSERT INTO sddr(id, name, departments) VALUES (nextval('sddr_id'), 'SDDR-KEDOUGOU', '[{"id": 19, "name": "KEDOUGOU"},{"id": 20, "name": "SALEMATA"},{"id": 21, "name": "SARAYA"}]');
INSERT INTO sddr(id, name, departments) VALUES (nextval('sddr_id'), 'SDDR-KOLDA', '[{"id": 41, "name": "KOLDA"},{"id": 42, "name": "VELINGARA"},{"id": 43, "name": "MEDINA YORO FOULAH"}]');
INSERT INTO sddr(id, name, departments) VALUES (nextval('sddr_id'), 'SDDR-LOUGA', '[{"id": 22, "name": "KEBEMER"},{"id": 23, "name": "LINGUERE"},{"id": 24, "name": "LOUGA"}]');
INSERT INTO sddr(id, name, departments) VALUES (nextval('sddr_id'), 'SDDR-MATAM', '[{"id": 25, "name": "MATAM"},{"id": 26, "name": "KANEL"},{"id": 27, "name": "RANEROU FERLO"}]');
INSERT INTO sddr(id, name, departments) VALUES (nextval('sddr_id'), 'SDDR-SAINT-LOUIS', '[{"id": 28, "name": "DAGANA"},{"id": 29, "name": "PODOR"},{"id": 30, "name": "SAINT LOUIS"}]');
INSERT INTO sddr(id, name, departments) VALUES (nextval('sddr_id'), 'SDDR-SEDHIOU', '[{"id": 44, "name": "SEDHIOU"},{"id": 45, "name": "BOUNKILING"},{"id": 46, "name": "GOUDOMP"}]');
INSERT INTO sddr(id, name, departments) VALUES (nextval('sddr_id'), 'SDDR-TAMBACOUNDA', '[{"id": 31, "name": "BAKEL"},{"id": 32, "name": "TAMBACOUNDA"},{"id": 33, "name": "GOUDIRY"},{"id": 34, "name": "KOUMPENTOUM"}]');
INSERT INTO sddr(id, name, departments) VALUES (nextval('sddr_id'), 'SDDR-THIES', '[{"id": 35, "name": "M''BOUR"},{"id": 36, "name": "THIES"},{"id": 37, "name": "TIVAOUANE"}]');
INSERT INTO sddr(id, name, departments) VALUES (nextval('sddr_id'), 'SDDR-ZIGUINCHOR', '[{"id": 38, "name": "BIGNONA"},{"id": 39, "name": "OUSSOUYE"},{"id": 40, "name": "ZIGUINCHOR"}]');

-- SUPPLIER DATA
INSERT INTO company(id, name) VALUES (nextval('company_id'), 'ALLIANCE ADS PYRAMID JAPPO');
INSERT INTO company(id, name) VALUES (nextval('company_id'), 'A FLO');
INSERT INTO company(id, name) VALUES (nextval('company_id'), 'AFRICA COMMERCE TRANSPORT');
INSERT INTO company(id, name) VALUES (nextval('company_id'), 'DAROU SALAM NOUR');
INSERT INTO company(id, name) VALUES (nextval('company_id'), 'ENTREPRISE ALADJI FALILOU MBACKE RTL');
INSERT INTO company(id, name) VALUES (nextval('company_id'), 'ETDM');
INSERT INTO company(id, name) VALUES (nextval('company_id'), 'ETG');
INSERT INTO company(id, name) VALUES (nextval('company_id'), 'ETS AMDY MOUSTAPHA DIOP');
INSERT INTO company(id, name) VALUES (nextval('company_id'), 'ETS MBAMBA TALL');
INSERT INTO company(id, name) VALUES (nextval('company_id'), 'ETS MOUSTAPHA THIAM');
INSERT INTO company(id, name) VALUES (nextval('company_id'), 'GIE DISPAC/S');
INSERT INTO company(id, name) VALUES (nextval('company_id'), 'GIE GLOBAL SEMENCES SENEGAL');
INSERT INTO company(id, name) VALUES (nextval('company_id'), 'GPEV');
INSERT INTO company(id, name) VALUES (nextval('company_id'), 'KAISER');
INSERT INTO company(id, name) VALUES (nextval('company_id'), 'MOHAMADOU KABIR SECK');
INSERT INTO company(id, name) VALUES (nextval('company_id'), 'MOUHAMED KA');
INSERT INTO company(id, name) VALUES (nextval('company_id'), 'NIAYE AGRO');
INSERT INTO company(id, name) VALUES (nextval('company_id'), 'PREST NIAYES');
INSERT INTO company(id, name) VALUES (nextval('company_id'), 'SCL TRADING INTERNATIONAL');
INSERT INTO company(id, name) VALUES (nextval('company_id'), 'SDA');
INSERT INTO company(id, name) VALUES (nextval('company_id'), 'SEDAB SARL');
INSERT INTO company(id, name) VALUES (nextval('company_id'), 'SEPAC');
INSERT INTO company(id, name) VALUES (nextval('company_id'), 'SIPTA');
INSERT INTO company(id, name) VALUES (nextval('company_id'), 'TECHNOLOGY CONSULTING SERVICE');
INSERT INTO company(id, name) VALUES (nextval('company_id'), 'TEPAN');
INSERT INTO company(id, name) VALUES (nextval('company_id'), 'TOP MOUNTAIN');
INSERT INTO company(id, name) VALUES (nextval('company_id'), 'TRANSFERT AFRICA');
INSERT INTO company(id, name) VALUES (nextval('company_id'), '3STS');
INSERT INTO company(id, name) VALUES (nextval('company_id'), 'AFRISEM VENTURES');
INSERT INTO company(id, name) VALUES (nextval('company_id'), 'AGROSAINE');
INSERT INTO company(id, name) VALUES (nextval('company_id'), 'ALE BUSINESS TRADING');
INSERT INTO company(id, name) VALUES (nextval('company_id'), 'AMKAS');
INSERT INTO company(id, name) VALUES (nextval('company_id'), 'ASTOL');
INSERT INTO company(id, name) VALUES (nextval('company_id'), 'BIOTECH');
INSERT INTO company(id, name) VALUES (nextval('company_id'), 'DABAKH SARL');
INSERT INTO company(id, name) VALUES (nextval('company_id'), 'DIOUBO SARL');
INSERT INTO company(id, name) VALUES (nextval('company_id'), 'DJOLOF AGRICOLE');
INSERT INTO company(id, name) VALUES (nextval('company_id'), 'ELEPHANT VERT');
INSERT INTO company(id, name) VALUES (nextval('company_id'), 'ETS DIONGUE GLOBAL BUSINESS');
INSERT INTO company(id, name) VALUES (nextval('company_id'), 'ETS TOUBA NDINDY SAM');
INSERT INTO company(id, name) VALUES (nextval('company_id'), 'GIE BOKK JOM');
INSERT INTO company(id, name) VALUES (nextval('company_id'), 'GLOBAL AGRO');
INSERT INTO company(id, name) VALUES (nextval('company_id'), 'GPEV');
INSERT INTO company(id, name) VALUES (nextval('company_id'), 'GREEN OK');
INSERT INTO company(id, name) VALUES (nextval('company_id'), 'GREEN&BIO');
INSERT INTO company(id, name) VALUES (nextval('company_id'), 'HYDROMAT');
INSERT INTO company(id, name) VALUES (nextval('company_id'), 'KIA BUSINESS');
INSERT INTO company(id, name) VALUES (nextval('company_id'), 'KIJANILAND');
INSERT INTO company(id, name) VALUES (nextval('company_id'), 'MAAK AGRO BUSINESS');
INSERT INTO company(id, name) VALUES (nextval('company_id'), 'OREX');
INSERT INTO company(id, name) VALUES (nextval('company_id'), 'SEDAB');
INSERT INTO company(id, name) VALUES (nextval('company_id'), 'SPIA');
INSERT INTO company(id, name) VALUES (nextval('company_id'), 'UNI AGRO AFRICA');