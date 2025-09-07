-- Create service
INSERT INTO agent_type(id, name) VALUES (nextval('agent_type_id'), 'DHORT');
INSERT INTO agent_type(id, name) VALUES (nextval('agent_type_id'), 'ANCAR');
INSERT INTO agent_type(id, name) VALUES (nextval('agent_type_id'), 'DRDR');
INSERT INTO agent_type(id, name) VALUES (nextval('agent_type_id'), 'SDDR');
INSERT INTO agent_type(id, name) VALUES (nextval('agent_type_id'), 'SODAGRI');
INSERT INTO agent_type(id, name) VALUES (nextval('agent_type_id'), 'SAID');
INSERT INTO agent_type(id, name) VALUES (nextval('agent_type_id'), 'CNCR');
INSERT INTO agent_type(id, name) VALUES (nextval('agent_type_id'), 'OPA');
INSERT INTO agent_type(id, name) VALUES (nextval('agent_type_id'), 'Coopérative');
INSERT INTO agent_type(id, name) VALUES (-100, 'Temporaire'); -- Agent Temporaire

-- Create Profile
INSERT INTO profile(profile_id, profile_code, profile_name) VALUES (nextval('profile_id'), 'ROOT', 'Root');
INSERT INTO profile(profile_id, profile_code, profile_name) VALUES (nextval('profile_id'), 'INTERNAL_ADMIN', 'Internal Admin');
INSERT INTO profile(profile_id, profile_code, profile_name) VALUES (nextval('profile_id'), 'INTERNAL', 'Internal');
INSERT INTO profile(profile_id, profile_code, profile_name) VALUES (nextval('profile_id'), 'AGENT', 'Agent');
INSERT INTO profile(profile_id, profile_code, profile_name) VALUES (nextval('profile_id'), 'SUPPLIER_COMPANY_ADMIN', 'Supplier company Admin');
INSERT INTO profile(profile_id, profile_code, profile_name) VALUES (nextval('profile_id'), 'SUPPLIER_ADMIN', 'Supplier Admin');
INSERT INTO profile(profile_id, profile_code, profile_name) VALUES (nextval('profile_id'), 'SUPPLIER', 'Supplier');


-- Create security function
INSERT INTO security_function(id, role) VALUES (nextval('security_function_id'), 'CREATE_AGENT');
INSERT INTO security_function(id, role) VALUES (nextval('security_function_id'), 'CREATE_SUPPLIER_COMPANY');
INSERT INTO security_function(id, role) VALUES (nextval('security_function_id'), 'CREATE_SUPPLIER_ADMIN');
INSERT INTO security_function(id, role) VALUES (nextval('security_function_id'), 'CREATE_SUPPLIER');
INSERT INTO security_function(id, role) VALUES (nextval('security_function_id'), 'CREATE_SUPPLIER_COMPANY_SERVICE_POINT');
INSERT INTO security_function(id, role) VALUES (nextval('security_function_id'), 'SUPPLIER');
INSERT INTO security_function(id, role) VALUES (nextval('security_function_id'), 'AGENT');
INSERT INTO security_function(id, role) VALUES (nextval('security_function_id'), 'INTERNAL');
INSERT INTO security_function(id, role) VALUES (nextval('security_function_id'), 'CREATE_CAMPAIGN');
INSERT INTO security_function(id, role) VALUES (nextval('security_function_id'), 'PUBLISH_CAMPAIGN');
INSERT INTO security_function(id, role) VALUES (nextval('security_function_id'), 'ALLOCATE_FERTILIZER');
INSERT INTO security_function(id, role) VALUES (nextval('security_function_id'), 'APPROVE_FERTILIZER_REQUEST');
INSERT INTO security_function(id, role) VALUES (nextval('security_function_id'), 'VIEW_STATISTICS');


-- Create Root user
INSERT INTO user_info(user_id, first_name, last_name, cni)
    VALUES ('6a6697d0-d9ab-11ef-aebe-325096b39f47', 'ADI', 'COMPAS', '1-000-1234-56789');

-- Create Root user profile
INSERT INTO user_profile(user_profile_id, user_id, profile_id) VALUES (nextval('user_profile_id'), '6a6697d0-d9ab-11ef-aebe-325096b39f47', 1);

-- Create Root user account
INSERT INTO account(account_id, username, user_id, password)
    VALUES (nextval('account_id'), '(+221) 77-835-17-00', '6a6697d0-d9ab-11ef-aebe-325096b39f47', '$2a$12$tlKgR8cCYYJlMYelVciOq.FZVjb2n/rT/Z9u2KdZuGIKYzHyqWtZu');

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
        (1, 11),
        (1, 12),
        (1, 13);