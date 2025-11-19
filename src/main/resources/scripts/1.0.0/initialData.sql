-- Create Profile
INSERT INTO profile(profile_id, profile_code, profile_name) VALUES (1, 'ROOT', 'ROOT');
INSERT INTO profile(profile_id, profile_code, profile_name) VALUES (2, 'DHORT_ADMIN', 'DHORT_ADMIN');
INSERT INTO profile(profile_id, profile_code, profile_name) VALUES (3, 'OTHER_DIRECTION_ADMIN', 'OTHER_DIRECTION_ADMIN');
INSERT INTO profile(profile_id, profile_code, profile_name) VALUES (4, 'DHORT_INTERNAL', 'DHORT_INTERNAL');
INSERT INTO profile(profile_id, profile_code, profile_name) VALUES (5, 'OTHER_DIRECTION_INTERNAL', 'OTHER_DIRECTION_INTERNAL');
INSERT INTO profile(profile_id, profile_code, profile_name) VALUES (6, 'SUPPLIER_COMPANY_ADMIN', 'SUPPLIER_COMPANY_ADMIN');
INSERT INTO profile(profile_id, profile_code, profile_name) VALUES (7, 'SUPPLIER_ADMIN', 'SUPPLIER_ADMIN');
INSERT INTO profile(profile_id, profile_code, profile_name) VALUES (8, 'SUPPLIER', 'SUPPLIER');
INSERT INTO profile(profile_id, profile_code, profile_name) VALUES (9, 'AGENT', 'AGENT');
INSERT INTO profile(profile_id, profile_code, profile_name) VALUES (10, 'PRODUCER', 'PRODUCER');


-- Create security function
INSERT INTO security_function(id, role) VALUES (nextval('security_function_id'), 'CREATE_DIRECTION');
INSERT INTO security_function(id, role) VALUES (nextval('security_function_id'), 'CREATE_INTERNAL_USER');
INSERT INTO security_function(id, role) VALUES (nextval('security_function_id'), 'CREATE_AGENT');
INSERT INTO security_function(id, role) VALUES (nextval('security_function_id'), 'CREATE_SUPPLIER_COMPANY');
INSERT INTO security_function(id, role) VALUES (nextval('security_function_id'), 'CREATE_SUPPLIER');
INSERT INTO security_function(id, role) VALUES (nextval('security_function_id'), 'CREATE_COMPANY_SERVICE_POINT');
INSERT INTO security_function(id, role) VALUES (nextval('security_function_id'), 'CREATE_CAMPAIGN');
INSERT INTO security_function(id, role) VALUES (nextval('security_function_id'), 'PUBLISH_CAMPAIGN');
INSERT INTO security_function(id, role) VALUES (nextval('security_function_id'), 'ALLOCATE_FERTILIZER');
INSERT INTO security_function(id, role) VALUES (nextval('security_function_id'), 'APPROVE_FERTILIZER_REQUEST');
INSERT INTO security_function(id, role) VALUES (nextval('security_function_id'), 'VIEW_STATISTICS');


-- Create Root user
INSERT INTO user_info(user_id, first_name, last_name, cni)
    VALUES ('6a6697d0-d9ab-11ef-aebe-325096b39f47', 'ADI', 'COMPAS', '1-000-1234-56789');

-- Create Root user profile
INSERT INTO user_profile(user_profile_id, user_id, profile_id) VALUES (1, '6a6697d0-d9ab-11ef-aebe-325096b39f47', 1);

-- Create Root user account
INSERT INTO account(account_id, username, user_id, password)
    VALUES (nextval('account_id'), '(+221) 77-835-17-00', '6a6697d0-d9ab-11ef-aebe-325096b39f47', '$2a$12$nLVEj/1mg4bZdDjQPZ3Usux.sBAm2W5lh6y3.9Fnz5.Q3PWm18hyi');

-- Create Root user_profile_security_function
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
        (1, 11);

-- Create DHORT direction
INSERT INTO direction(id, acronym, name)
VALUES (1, 'DHORT', 'DHORT');
-- Create DHORT Admin
INSERT INTO user_info(user_id, first_name, last_name, cni)
VALUES ('61a6697d0-d9ab-11ef-aebe-325096b39f48', 'DHORT', 'DHORT', '2-001-1234-56789');
-- Create internal user
INSERT INTO internal_user(internal_user_id, direction_id)
VALUES ('61a6697d0-d9ab-11ef-aebe-325096b39f48', 1);

-- Create DHORT user profile
INSERT INTO user_profile(user_profile_id, user_id, profile_id) VALUES (2, '61a6697d0-d9ab-11ef-aebe-325096b39f48', 2);

-- Create Root user account
INSERT INTO account(account_id, username, user_id, password)
VALUES (nextval('account_id'), '(+221) 77-835-17-02', '61a6697d0-d9ab-11ef-aebe-325096b39f48', '$2a$12$nLVEj/1mg4bZdDjQPZ3Usux.sBAm2W5lh6y3.9Fnz5.Q3PWm18hyi');

-- Create Root user_profile_security_function
INSERT INTO user_profile_security_function(user_profile_id, security_function_id)
VALUES
    (2, 1),
    (2, 2),
    (2, 3),
    (2, 4),
    (2, 5),
    (2, 6),
    (2, 7),
    (2, 8),
    (2, 9),
    (2, 10),
    (2, 11);


-- Create agent type
INSERT INTO agent_type(id, name, direction_id) VALUES (nextval('agent_type_id'), 'DHORT', 1);
INSERT INTO agent_type(id, name, direction_id) VALUES (-100, 'Temporaire', -1); -- Agent Temporaire