-- -----------------------------------------------------------------------------
-- 1. COLLEGES & COMPANIES
-- -----------------------------------------------------------------------------
INSERT INTO college (id, name, address, website, email_domain, created_at, updated_at)
VALUES (1, 'Pune Institute of Technology', 'Pune, Maharashtra', 'www.pit.edu', 'pit.edu', CURRENT_TIMESTAMP, CURRENT_TIMESTAMP);

INSERT INTO company (id, name, website_url, location, description, industry_type, is_verified, hr_email, created_at, updated_at)
VALUES (1, 'TechNova Solutions', 'www.technova.com', 'Pune, Maharashtra', 'Leading software development firm.', 'IT_SERVICES', true, 'hr@technova.com', CURRENT_TIMESTAMP, CURRENT_TIMESTAMP);

-- -----------------------------------------------------------------------------
-- 2. USERS (Password: "$2a$12$MfySVJjBnwx88fIBo77qZOUKQKcoQYJhaw4Q0aiAKzwcmUKMzxGZu")
-- -----------------------------------------------------------------------------
-- Super Admin
INSERT INTO users (id, email, password, role, is_active, created_at, updated_at)
VALUES (1, 'superadmin@internsetu.com', '$2a$12$MfySVJjBnwx88fIBo77qZOUKQKcoQYJhaw4Q0aiAKzwcmUKMzxGZu', 'SUPER_ADMIN', true, CURRENT_TIMESTAMP, CURRENT_TIMESTAMP);

-- College Admin
INSERT INTO users (id, email, password, role, is_active, created_at, updated_at)
VALUES (2, 'admin@pit.edu', '$2a$12$MfySVJjBnwx88fIBo77qZOUKQKcoQYJhaw4Q0aiAKzwcmUKMzxGZu', 'COLLEGE_ADMIN', true, CURRENT_TIMESTAMP, CURRENT_TIMESTAMP);

-- TPO
INSERT INTO users (id, email, password, role, is_active, created_at, updated_at)
VALUES (3, 'tpo@pit.edu', '$2a$12$MfySVJjBnwx88fIBo77qZOUKQKcoQYJhaw4Q0aiAKzwcmUKMzxGZu', 'TPO', true, CURRENT_TIMESTAMP, CURRENT_TIMESTAMP);

-- Teacher
INSERT INTO users (id, email, password, role, is_active, created_at, updated_at)
VALUES (4, 'prof.sharma@pit.edu', '$2a$12$MfySVJjBnwx88fIBo77qZOUKQKcoQYJhaw4Q0aiAKzwcmUKMzxGZu', 'TEACHER', true, CURRENT_TIMESTAMP, CURRENT_TIMESTAMP);

-- Student
INSERT INTO users (id, email, password, role, is_active, created_at, updated_at)
VALUES (5, 'mukesh@pit.edu', '$2a$12$MfySVJjBnwx88fIBo77qZOUKQKcoQYJhaw4Q0aiAKzwcmUKMzxGZu', 'STUDENT', true, CURRENT_TIMESTAMP, CURRENT_TIMESTAMP);

-- HR
INSERT INTO users (id, email, password, role, is_active, created_at, updated_at)
VALUES (6, 'hr@technova.com', '$2a$12$MfySVJjBnwx88fIBo77qZOUKQKcoQYJhaw4Q0aiAKzwcmUKMzxGZu', 'HR', true, CURRENT_TIMESTAMP, CURRENT_TIMESTAMP);

-- Recruiter
INSERT INTO users (id, email, password, role, is_active, created_at, updated_at)
VALUES (7, 'recruiter@technova.com', '$2a$12$MfySVJjBnwx88fIBo77qZOUKQKcoQYJhaw4Q0aiAKzwcmUKMzxGZu', 'RECRUITER', true, CURRENT_TIMESTAMP, CURRENT_TIMESTAMP);

-- -----------------------------------------------------------------------------
-- 3. PROFILES (Linked by user_id)
-- -----------------------------------------------------------------------------
-- Placement Cell (Admin & TPO)
INSERT INTO placement_cell (user_id, college_id, employee_id, designation, phone_number, cabin_location)
VALUES (2, 1, 'CA-001', 'College Administrator', '9876543210', 'Admin Block A');

INSERT INTO placement_cell (user_id, college_id, employee_id, designation, phone_number, cabin_location)
VALUES (3, 1, 'TPO-001', 'Head of Placements', '9876543211', 'Placement Office, Ground Floor');

-- Teacher
INSERT INTO teacher (user_id, college_id, employee_id, designation, department, qualification, specialization, phone_number, cabin_location)
VALUES (4, 1, 'FAC-101', 'Assistant Professor', 'Computer Science', 'Ph.D.', 'Machine Learning', '9876543212', 'CS Block, Room 204');

-- Student (Note: gender is stored as ordinal default by Hibernate since @Enumerated isn't on the field. 0 = MALE)
INSERT INTO student (user_id, college_id, prn, phone_number, gender, date_of_birth, graduation_year, course, branch, panel, about, resume_link)
VALUES (5, 1, 'PRN20240001', '9876543213', 0, '2003-08-15', '2026', 'B.Tech', 'Computer Science', 'Panel A', 'Passionate full-stack developer.', 'https://link-to-resume.com');

-- Employers (HR & Recruiter)
INSERT INTO employer (user_id, company_id, linkedin_profile)
VALUES (6, 1, 'https://linkedin.com/in/hr-technova');

INSERT INTO employer (user_id, company_id, linkedin_profile)
VALUES (7, 1, 'https://linkedin.com/in/rec-technova');

-- -----------------------------------------------------------------------------
-- 4. PUBLIC DATA (Skills & Social Media)
-- -----------------------------------------------------------------------------
INSERT INTO skill (id, name) VALUES
                                 (1, 'Java'),
                                 (2, 'Spring Boot'),
                                 (3, 'React.js'),
                                 (4, 'Next.js'),
                                 (5, 'PostgreSQL'),
                                 (6, 'TypeScript'),
                                 (7, 'C++'),
                                 (8, 'Python');

INSERT INTO social_media_platform (id, name, icon_url) VALUES
                                                           (1, 'LinkedIn', '/icons/linkedin.png'),
                                                           (2, 'GitHub', '/icons/github.png'),
                                                           (3, 'Twitter', '/icons/twitter.png'),
                                                           (4, 'Portfolio', '/icons/portfolio.png');

-- -----------------------------------------------------------------------------
-- 5. RESET SEQUENCES (Crucial for Postgres / GenerationType.IDENTITY)
-- -----------------------------------------------------------------------------
-- This prevents Hibernate from throwing "duplicate key value violates unique constraint"
-- when it tries to generate an ID that we just manually inserted.
ALTER SEQUENCE users_id_seq RESTART WITH 100;
ALTER SEQUENCE college_id_seq RESTART WITH 100;
ALTER SEQUENCE company_id_seq RESTART WITH 100;
ALTER SEQUENCE skill_id_seq RESTART WITH 100;
ALTER SEQUENCE social_media_platform_id_seq RESTART WITH 100;