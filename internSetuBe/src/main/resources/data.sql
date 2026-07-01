-- -----------------------------------------------------------------------------
-- 1. COLLEGES & COMPANIES
-- -----------------------------------------------------------------------------
INSERT INTO college (id, name, address, website, email_domain, created_at, updated_at) VALUES
                                                                                           (1, 'Pune Institute of Technology', 'Pune, Maharashtra', 'www.pit.edu', 'pit.edu', CURRENT_TIMESTAMP, CURRENT_TIMESTAMP),
                                                                                           (2, 'Mumbai College of Engineering', 'Mumbai, Maharashtra', 'www.mce.edu', 'mce.edu', CURRENT_TIMESTAMP, CURRENT_TIMESTAMP),
                                                                                           (3, 'Bangalore Tech University', 'Bangalore, Karnataka', 'www.btu.edu', 'btu.edu', CURRENT_TIMESTAMP, CURRENT_TIMESTAMP);

INSERT INTO company (id, name, website_url, location, description, industry_type, is_verified, hr_email, created_at, updated_at) VALUES
                                                                                                                                     (1, 'TechNova Solutions', 'www.technova.com', 'Pune, Maharashtra', 'Leading software development firm.', 'IT_SERVICES', true, 'hr@technova.com', CURRENT_TIMESTAMP, CURRENT_TIMESTAMP),
                                                                                                                                     (2, 'Apex Financials', 'www.apexfin.com', 'Mumbai, Maharashtra', 'Fintech software solutions.', 'FINANCE_AND_BANKING', true, 'hr@apexfin.com', CURRENT_TIMESTAMP, CURRENT_TIMESTAMP),
                                                                                                                                     (3, 'CloudCore Innovations', 'www.cloudcore.com', 'Bangalore, Karnataka', 'Cloud infrastructure provider.', 'SOFTWARE_DEVELOPMENT', true, 'hr@cloudcore.com', CURRENT_TIMESTAMP, CURRENT_TIMESTAMP);
-- -----------------------------------------------------------------------------
-- 2. USERS (Password: "$2a$12$MfySVJjBnwx88fIBo77qZOUKQKcoQYJhaw4Q0aiAKzwcmUKMzxGZu")
-- -----------------------------------------------------------------------------
-- Super Admin (1)
INSERT INTO users (id, email, password, role, is_active, created_at, updated_at) VALUES
    (1, 'superadmin@internsetu.com', '$2a$12$MfySVJjBnwx88fIBo77qZOUKQKcoQYJhaw4Q0aiAKzwcmUKMzxGZu', 'SUPER_ADMIN', true, CURRENT_TIMESTAMP, CURRENT_TIMESTAMP);

-- College Admins (2, 3, 4)
INSERT INTO users (id, email, password, role, is_active, created_at, updated_at) VALUES
                                                                                     (2, 'admin@pit.edu', '$2a$12$MfySVJjBnwx88fIBo77qZOUKQKcoQYJhaw4Q0aiAKzwcmUKMzxGZu', 'COLLEGE_ADMIN', true, CURRENT_TIMESTAMP, CURRENT_TIMESTAMP),
                                                                                     (3, 'admin@mce.edu', '$2a$12$MfySVJjBnwx88fIBo77qZOUKQKcoQYJhaw4Q0aiAKzwcmUKMzxGZu', 'COLLEGE_ADMIN', true, CURRENT_TIMESTAMP, CURRENT_TIMESTAMP),
                                                                                     (4, 'admin@btu.edu', '$2a$12$MfySVJjBnwx88fIBo77qZOUKQKcoQYJhaw4Q0aiAKzwcmUKMzxGZu', 'COLLEGE_ADMIN', true, CURRENT_TIMESTAMP, CURRENT_TIMESTAMP);

-- TPOs (5, 6, 7)
INSERT INTO users (id, email, password, role, is_active, created_at, updated_at) VALUES
                                                                                     (5, 'tpo@pit.edu', '$2a$12$MfySVJjBnwx88fIBo77qZOUKQKcoQYJhaw4Q0aiAKzwcmUKMzxGZu', 'TPO', true, CURRENT_TIMESTAMP, CURRENT_TIMESTAMP),
                                                                                     (6, 'tpo@mce.edu', '$2a$12$MfySVJjBnwx88fIBo77qZOUKQKcoQYJhaw4Q0aiAKzwcmUKMzxGZu', 'TPO', true, CURRENT_TIMESTAMP, CURRENT_TIMESTAMP),
                                                                                     (7, 'tpo@btu.edu', '$2a$12$MfySVJjBnwx88fIBo77qZOUKQKcoQYJhaw4Q0aiAKzwcmUKMzxGZu', 'TPO', true, CURRENT_TIMESTAMP, CURRENT_TIMESTAMP);

-- Teachers (8, 9, 10)
INSERT INTO users (id, email, password, role, is_active, created_at, updated_at) VALUES
                                                                                     (8, 'prof.sharma@pit.edu', '$2a$12$MfySVJjBnwx88fIBo77qZOUKQKcoQYJhaw4Q0aiAKzwcmUKMzxGZu', 'TEACHER', true, CURRENT_TIMESTAMP, CURRENT_TIMESTAMP),
                                                                                     (9, 'prof.desai@mce.edu', '$2a$12$MfySVJjBnwx88fIBo77qZOUKQKcoQYJhaw4Q0aiAKzwcmUKMzxGZu', 'TEACHER', true, CURRENT_TIMESTAMP, CURRENT_TIMESTAMP),
                                                                                     (10, 'prof.reddy@btu.edu', '$2a$12$MfySVJjBnwx88fIBo77qZOUKQKcoQYJhaw4Q0aiAKzwcmUKMzxGZu', 'TEACHER', true, CURRENT_TIMESTAMP, CURRENT_TIMESTAMP);

-- Students: College 1 - PIT (11 to 15)
INSERT INTO users (id, email, password, role, is_active, created_at, updated_at) VALUES
                                                                                     (11, 'mukesh@pit.edu', '$2a$12$MfySVJjBnwx88fIBo77qZOUKQKcoQYJhaw4Q0aiAKzwcmUKMzxGZu', 'STUDENT', true, CURRENT_TIMESTAMP, CURRENT_TIMESTAMP),
                                                                                     (12, 'rahul@pit.edu', '$2a$12$MfySVJjBnwx88fIBo77qZOUKQKcoQYJhaw4Q0aiAKzwcmUKMzxGZu', 'STUDENT', true, CURRENT_TIMESTAMP, CURRENT_TIMESTAMP),
                                                                                     (13, 'priya@pit.edu', '$2a$12$MfySVJjBnwx88fIBo77qZOUKQKcoQYJhaw4Q0aiAKzwcmUKMzxGZu', 'STUDENT', true, CURRENT_TIMESTAMP, CURRENT_TIMESTAMP),
                                                                                     (14, 'amit@pit.edu', '$2a$12$MfySVJjBnwx88fIBo77qZOUKQKcoQYJhaw4Q0aiAKzwcmUKMzxGZu', 'STUDENT', true, CURRENT_TIMESTAMP, CURRENT_TIMESTAMP),
                                                                                     (15, 'neha@pit.edu', '$2a$12$MfySVJjBnwx88fIBo77qZOUKQKcoQYJhaw4Q0aiAKzwcmUKMzxGZu', 'STUDENT', true, CURRENT_TIMESTAMP, CURRENT_TIMESTAMP);

-- Students: College 2 - MCE (16 to 20)
INSERT INTO users (id, email, password, role, is_active, created_at, updated_at) VALUES
                                                                                     (16, 'rohit@mce.edu', '$2a$12$MfySVJjBnwx88fIBo77qZOUKQKcoQYJhaw4Q0aiAKzwcmUKMzxGZu', 'STUDENT', true, CURRENT_TIMESTAMP, CURRENT_TIMESTAMP),
                                                                                     (17, 'sneha@mce.edu', '$2a$12$MfySVJjBnwx88fIBo77qZOUKQKcoQYJhaw4Q0aiAKzwcmUKMzxGZu', 'STUDENT', true, CURRENT_TIMESTAMP, CURRENT_TIMESTAMP),
                                                                                     (18, 'vikram@mce.edu', '$2a$12$MfySVJjBnwx88fIBo77qZOUKQKcoQYJhaw4Q0aiAKzwcmUKMzxGZu', 'STUDENT', true, CURRENT_TIMESTAMP, CURRENT_TIMESTAMP),
                                                                                     (19, 'pooja@mce.edu', '$2a$12$MfySVJjBnwx88fIBo77qZOUKQKcoQYJhaw4Q0aiAKzwcmUKMzxGZu', 'STUDENT', true, CURRENT_TIMESTAMP, CURRENT_TIMESTAMP),
                                                                                     (20, 'karan@mce.edu', '$2a$12$MfySVJjBnwx88fIBo77qZOUKQKcoQYJhaw4Q0aiAKzwcmUKMzxGZu', 'STUDENT', true, CURRENT_TIMESTAMP, CURRENT_TIMESTAMP);

-- Students: College 3 - BTU (21 to 25)
INSERT INTO users (id, email, password, role, is_active, created_at, updated_at) VALUES
                                                                                     (21, 'arjun@btu.edu', '$2a$12$MfySVJjBnwx88fIBo77qZOUKQKcoQYJhaw4Q0aiAKzwcmUKMzxGZu', 'STUDENT', true, CURRENT_TIMESTAMP, CURRENT_TIMESTAMP),
                                                                                     (22, 'divya@btu.edu', '$2a$12$MfySVJjBnwx88fIBo77qZOUKQKcoQYJhaw4Q0aiAKzwcmUKMzxGZu', 'STUDENT', true, CURRENT_TIMESTAMP, CURRENT_TIMESTAMP),
                                                                                     (23, 'karthik@btu.edu', '$2a$12$MfySVJjBnwx88fIBo77qZOUKQKcoQYJhaw4Q0aiAKzwcmUKMzxGZu', 'STUDENT', true, CURRENT_TIMESTAMP, CURRENT_TIMESTAMP),
                                                                                     (24, 'anjali@btu.edu', '$2a$12$MfySVJjBnwx88fIBo77qZOUKQKcoQYJhaw4Q0aiAKzwcmUKMzxGZu', 'STUDENT', true, CURRENT_TIMESTAMP, CURRENT_TIMESTAMP),
                                                                                     (25, 'surya@btu.edu', '$2a$12$MfySVJjBnwx88fIBo77qZOUKQKcoQYJhaw4Q0aiAKzwcmUKMzxGZu', 'STUDENT', true, CURRENT_TIMESTAMP, CURRENT_TIMESTAMP);

-- HRs (26, 27, 28)
INSERT INTO users (id, email, password, role, is_active, created_at, updated_at) VALUES
                                                                                     (26, 'hr@technova.com', '$2a$12$MfySVJjBnwx88fIBo77qZOUKQKcoQYJhaw4Q0aiAKzwcmUKMzxGZu', 'HR', true, CURRENT_TIMESTAMP, CURRENT_TIMESTAMP),
                                                                                     (27, 'hr@apexfin.com', '$2a$12$MfySVJjBnwx88fIBo77qZOUKQKcoQYJhaw4Q0aiAKzwcmUKMzxGZu', 'HR', true, CURRENT_TIMESTAMP, CURRENT_TIMESTAMP),
                                                                                     (28, 'hr@cloudcore.com', '$2a$12$MfySVJjBnwx88fIBo77qZOUKQKcoQYJhaw4Q0aiAKzwcmUKMzxGZu', 'HR', true, CURRENT_TIMESTAMP, CURRENT_TIMESTAMP);

-- Recruiters (29, 30, 31)
INSERT INTO users (id, email, password, role, is_active, created_at, updated_at) VALUES
                                                                                     (29, 'recruiter@technova.com', '$2a$12$MfySVJjBnwx88fIBo77qZOUKQKcoQYJhaw4Q0aiAKzwcmUKMzxGZu', 'RECRUITER', true, CURRENT_TIMESTAMP, CURRENT_TIMESTAMP),
                                                                                     (30, 'recruiter@apexfin.com', '$2a$12$MfySVJjBnwx88fIBo77qZOUKQKcoQYJhaw4Q0aiAKzwcmUKMzxGZu', 'RECRUITER', true, CURRENT_TIMESTAMP, CURRENT_TIMESTAMP),
                                                                                     (31, 'recruiter@cloudcore.com', '$2a$12$MfySVJjBnwx88fIBo77qZOUKQKcoQYJhaw4Q0aiAKzwcmUKMzxGZu', 'RECRUITER', true, CURRENT_TIMESTAMP, CURRENT_TIMESTAMP);


-- -----------------------------------------------------------------------------
-- 3. PROFILES (Linked by user_id and college/company ids)
-- -----------------------------------------------------------------------------
-- College Admins
INSERT INTO placement_cell (user_id, college_id, employee_id, designation, phone_number, cabin_location) VALUES
                                                                                                             (2, 1, 'CA-101', 'College Administrator', '9876543210', 'Admin Block A'),
                                                                                                             (3, 2, 'CA-201', 'College Administrator', '9876543220', 'Main Building 1st Floor'),
                                                                                                             (4, 3, 'CA-301', 'College Administrator', '9876543230', 'Registrar Office');

-- TPOs
INSERT INTO placement_cell (user_id, college_id, employee_id, designation, phone_number, cabin_location) VALUES
                                                                                                             (5, 1, 'TPO-101', 'Head of Placements', '9876543211', 'Placement Office, Ground Floor'),
                                                                                                             (6, 2, 'TPO-201', 'Placement Director', '9876543221', 'Career Center, Wing B'),
                                                                                                             (7, 3, 'TPO-301', 'Corporate Relations', '9876543231', 'TPO Cell, Block C');

-- Teachers
INSERT INTO teacher (user_id, college_id, employee_id, designation, department, qualification, specialization, phone_number, cabin_location) VALUES
                                                                                                                                                 (8, 1, 'FAC-101', 'Assistant Professor', 'Computer Science', 'Ph.D.', 'Machine Learning', '9876543212', 'CS Block, Room 204'),
                                                                                                                                                 (9, 2, 'FAC-201', 'Associate Professor', 'Information Technology', 'M.Tech', 'Data Science', '9876543222', 'IT Dept, Room 301'),
                                                                                                                                                 (10, 3, 'FAC-301', 'Professor', 'Electronics', 'Ph.D.', 'IoT', '9876543232', 'EC Wing, Room 108');

-- Students (College 1 - PIT)
INSERT INTO student (user_id, college_id, prn, phone_number, gender, date_of_birth, graduation_year, course, branch, panel, about, resume_link) VALUES
                                                                                                                                                    (11, 1, 'PRN20240001', '9876543213', 0, '2004-05-20', '2026', 'B.Tech', 'Computer Science Engineering', 'Panel A', 'Passionate full-stack developer with a focus on high-performance backends.', 'https://link-to-resume.com/11'),
                                                                                                                                                    (12, 1, 'PRN20240002', '9876543214', 0, '2003-11-12', '2026', 'B.Tech', 'Information Technology', 'Panel B', 'Cloud architecture enthusiast.', 'https://link-to-resume.com/12'),
                                                                                                                                                    (13, 1, 'PRN20240003', '9876543215', 1, '2004-02-28', '2026', 'B.Tech', 'Computer Science Engineering', 'Panel A', 'UI/UX designer and frontend developer.', 'https://link-to-resume.com/13'),
                                                                                                                                                    (14, 1, 'PRN20240004', '9876543216', 0, '2003-09-05', '2026', 'B.Tech', 'Electronics', 'Panel C', 'Embedded systems researcher.', 'https://link-to-resume.com/14'),
                                                                                                                                                    (15, 1, 'PRN20240005', '9876543217', 1, '2004-07-19', '2026', 'B.Tech', 'Information Technology', 'Panel B', 'Aspiring data scientist.', 'https://link-to-resume.com/15');

-- Students (College 2 - MCE)
INSERT INTO student (user_id, college_id, prn, phone_number, gender, date_of_birth, graduation_year, course, branch, panel, about, resume_link) VALUES
                                                                                                                                                    (16, 2, 'MCE24001', '9876543223', 0, '2003-04-10', '2026', 'B.E.', 'Computer Engineering', 'Div 1', 'Competitive programmer.', 'https://link-to-resume.com/16'),
                                                                                                                                                    (17, 2, 'MCE24002', '9876543224', 1, '2004-01-22', '2026', 'B.E.', 'Computer Engineering', 'Div 1', 'Backend Java developer.', 'https://link-to-resume.com/17'),
                                                                                                                                                    (18, 2, 'MCE24003', '9876543225', 0, '2003-12-05', '2026', 'B.E.', 'IT', 'Div 2', 'Open source contributor.', 'https://link-to-resume.com/18'),
                                                                                                                                                    (19, 2, 'MCE24004', '9876543226', 1, '2004-06-15', '2026', 'B.E.', 'Data Science', 'Div 3', 'AI/ML enthusiast.', 'https://link-to-resume.com/19'),
                                                                                                                                                    (20, 2, 'MCE24005', '9876543227', 0, '2003-08-30', '2026', 'B.E.', 'IT', 'Div 2', 'Cybersecurity student.', 'https://link-to-resume.com/20');

-- Students (College 3 - BTU)
INSERT INTO student (user_id, college_id, prn, phone_number, gender, date_of_birth, graduation_year, course, branch, panel, about, resume_link) VALUES
                                                                                                                                                    (21, 3, 'BTU2024A1', '9876543233', 0, '2003-03-14', '2026', 'B.Tech', 'CSE', 'Batch A', 'Blockchain developer.', 'https://link-to-resume.com/21'),
                                                                                                                                                    (22, 3, 'BTU2024A2', '9876543234', 1, '2004-09-21', '2026', 'B.Tech', 'CSE', 'Batch A', 'React Native mobile dev.', 'https://link-to-resume.com/22'),
                                                                                                                                                    (23, 3, 'BTU2024B1', '9876543235', 0, '2003-05-11', '2026', 'B.Tech', 'ECE', 'Batch B', 'Hardware programming.', 'https://link-to-resume.com/23'),
                                                                                                                                                    (24, 3, 'BTU2024B2', '9876543236', 1, '2004-10-08', '2026', 'B.Tech', 'ECE', 'Batch B', 'IoT and smart devices.', 'https://link-to-resume.com/24'),
                                                                                                                                                    (25, 3, 'BTU2024C1', '9876543237', 0, '2003-01-25', '2026', 'B.Tech', 'AI', 'Batch C', 'NLP and LLM research.', 'https://link-to-resume.com/25');

-- Employers (HR & Recruiters mapped to Companies 1, 2, 3)
INSERT INTO employer (user_id, company_id, linkedin_profile) VALUES
                                                                 (26, 1, 'https://linkedin.com/in/hr-technova'),
                                                                 (27, 2, 'https://linkedin.com/in/hr-apexfin'),
                                                                 (28, 3, 'https://linkedin.com/in/hr-cloudcore'),
                                                                 (29, 1, 'https://linkedin.com/in/rec-technova'),
                                                                 (30, 2, 'https://linkedin.com/in/rec-apexfin'),
                                                                 (31, 3, 'https://linkedin.com/in/rec-cloudcore');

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
                                 (8, 'Python'),
                                 (9, 'C#'),
                                 (10, 'C'),
                                 (11, 'JavaScript');

INSERT INTO social_media_platform (id, name, icon_url) VALUES
                                                           (1, 'LinkedIn', '/icons/linkedin.png'),
                                                           (2, 'GitHub', '/icons/github.png'),
                                                           (3, 'Twitter', '/icons/twitter.png'),
                                                           (4, 'Portfolio', '/icons/portfolio.png');

-- -----------------------------------------------------------------------------
-- 5. RESET SEQUENCES
-- -----------------------------------------------------------------------------
ALTER SEQUENCE users_id_seq RESTART WITH 100;
ALTER SEQUENCE college_id_seq RESTART WITH 100;
ALTER SEQUENCE company_id_seq RESTART WITH 100;
ALTER SEQUENCE skill_id_seq RESTART WITH 100;
ALTER SEQUENCE social_media_platform_id_seq RESTART WITH 100;