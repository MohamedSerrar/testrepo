-- Clean tables for repeatable local/dev seeds
DELETE FROM interviews;
DELETE FROM applications;
DELETE FROM job_required_skills;
DELETE FROM jobs;
DELETE FROM users;

-- Users
INSERT INTO users (email, password, first_name, last_name, role, enabled, created_at)
VALUES
  ('applicant1@example.com', 'password', 'Alice', 'Applicant', 'APPLICANT', TRUE, CURRENT_TIMESTAMP),
  ('applicant2@example.com', 'password', 'Bob', 'Seeker', 'APPLICANT', TRUE, CURRENT_TIMESTAMP),
  ('recruiter1@example.com', 'password', 'Rita', 'Recruiter', 'RECRUITER', TRUE, CURRENT_TIMESTAMP);

-- Jobs
INSERT INTO jobs (title, description, location, type, salary_min, salary_max, status, recruiter_id, created_at, updated_at)
VALUES
  ('Java Developer', 'Build backend services in Java/Spring.', 'Remote', 'FULL_TIME', 60000, 85000, 'OPEN', 3, CURRENT_TIMESTAMP, CURRENT_TIMESTAMP),
  ('Frontend Engineer', 'React + TypeScript UI work.', 'Hybrid', 'FULL_TIME', 55000, 80000, 'OPEN', 3, CURRENT_TIMESTAMP, CURRENT_TIMESTAMP);

-- Job required skills
INSERT INTO job_required_skills (job_id, required_skills)
VALUES
  (1, 'Java'),
  (1, 'Spring'),
  (1, 'SQL'),
  (2, 'React'),
  (2, 'TypeScript'),
  (2, 'CSS');

-- Applications
INSERT INTO applications (job_id, applicant_id, cover_letter, cv_path, status, matching_score, applied_at)
VALUES
  (1, 1, 'I love backend work', '/cvs/alice.pdf', 'PENDING', 0.82, CURRENT_TIMESTAMP),
  (2, 2, 'Frontend is my passion', '/cvs/bob.pdf', 'REVIEWED', 0.76, CURRENT_TIMESTAMP);

-- Interviews
INSERT INTO interviews (application_id, scheduled_at, location, meeting_link, notes, status, created_at)
VALUES
  (1, CURRENT_TIMESTAMP + INTERVAL '2 DAY', 'Remote', 'https://meet.example.com/java', 'Technical interview', 'SCHEDULED', CURRENT_TIMESTAMP);
