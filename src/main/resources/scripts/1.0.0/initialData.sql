-- Create Profile
INSERT INTO profile(profile_id, profile_code, profile_name) VALUES (1, 'ROOT', 'Root');
INSERT INTO profile(profile_id, profile_code, profile_name) VALUES (2, 'ADMIN', 'Admin');
INSERT INTO profile(profile_id, profile_code, profile_name) VALUES (3, 'AGENT', 'Agent');
INSERT INTO profile(profile_id, profile_code, profile_name) VALUES (4, 'PRODUCER', 'Producer');

-- Create Root user
INSERT INTO user_info(user_id, first_name, last_name, date_of_birth, cni, organization_id)
    VALUES ('6a6697d0-d9ab-11ef-aebe-325096b39f47', 'ADI', 'ADI', '2025-01-10', 'cni-adi', -1);

-- Create Root user profile
INSERT INTO user_profile(user_profile_id, user_id, profile_id) VALUES (1, '6a6697d0-d9ab-11ef-aebe-325096b39f47', 1);

-- Create Root user account
INSERT INTO account(account_id, account_name, user_id, password)
    VALUES (1, 'adi', '6a6697d0-d9ab-11ef-aebe-325096b39f47', '$2a$12$tlKgR8cCYYJlMYelVciOq.FZVjb2n/rT/Z9u2KdZuGIKYzHyqWtZu');