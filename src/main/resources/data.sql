-- Insert dummy users (Students, Managers, Admins)
-- Password is 'password123' for all users for testing

-- Admins
INSERT INTO users (username, password, email, role, active) VALUES
('admin1', 'password123', 'admin1@campus.com', 'ADMIN', true),
('admin2', 'password123', 'admin2@campus.com', 'ADMIN', true);

-- Managers
INSERT INTO users (username, password, email, role, active) VALUES
('manager1', 'password123', 'manager1@campus.com', 'MANAGER', true),
('manager2', 'password123', 'manager2@campus.com', 'MANAGER', true),
('manager3', 'password123', 'manager3@campus.com', 'MANAGER', true),
('manager4', 'password123', 'manager4@campus.com', 'MANAGER', true);

-- Students
INSERT INTO users (username, password, email, role, active) VALUES
('student1', 'password123', 'student1@campus.com', 'STUDENT', true),
('student2', 'password123', 'student2@campus.com', 'STUDENT', true),
('student3', 'password123', 'student3@campus.com', 'STUDENT', true),
('student4', 'password123', 'student4@campus.com', 'STUDENT', true),
('student5', 'password123', 'student5@campus.com', 'STUDENT', true),
('student6', 'password123', 'student6@campus.com', 'STUDENT', true),
('student7', 'password123', 'student7@campus.com', 'STUDENT', true),
('student8', 'password123', 'student8@campus.com', 'STUDENT', true);

-- Insert dummy clubs
INSERT INTO club (name, description, manager_id) VALUES
('Computer Science Club', 'A club for computer science enthusiasts to learn, share knowledge, and work on exciting projects together. We organize coding competitions, hackathons, and tech talks.', 3),
('Photography Club', 'Capture moments and learn the art of photography. We organize photo walks, exhibitions, and workshops with professional photographers.', 4),
('Debate Society', 'Sharpen your critical thinking and public speaking skills through organized debates on various topics. We participate in inter-university competitions.', 5),
('Environmental Club', 'Work towards a sustainable future through various environmental initiatives, tree planting, and awareness campaigns on campus and beyond.', 6),
('Music Band', 'For music lovers who want to perform, compose, and collaborate. We organize concerts, open mic nights, and music festivals throughout the year.', 3);

-- Insert dummy events
INSERT INTO event (title, description, date_time, location, max_participants, club_id) VALUES
('Hackathon 2025', 'A 24-hour coding marathon where teams compete to build innovative solutions. Prizes worth $5000 and recruitment opportunities available.', '2025-12-15 09:00:00', 'Engineering Building, Lab 101', 50, 1),
('Photography Workshop', 'Learn professional photography techniques from award-winning photographer John Smith. Topics include composition, lighting, and post-processing.', '2025-12-20 14:00:00', 'Arts Building, Room 205', 30, 2),
('Debate Competition Finals', 'The final round of our annual debate championship. Topic: "Technology is making us less human." Watch our best debaters compete!', '2025-12-18 18:00:00', 'Main Auditorium', 100, 3),
('Campus Cleanup Drive', 'Join us in making our campus cleaner and greener! Bring your friends, gloves provided. Refreshments will be served.', '2025-12-12 08:00:00', 'Campus Main Gate', 80, 4),
('Winter Concert', 'Our semester-end concert featuring performances by student bands and solo artists. Free entry for all students!', '2025-12-22 19:00:00', 'University Theater', 200, 5),
('AI & Machine Learning Talk', 'Guest lecture by Dr. Sarah Johnson from MIT on the future of AI and career opportunities in machine learning. Q&A session included.', '2025-12-25 15:00:00', 'Engineering Building, Auditorium', 150, 1),
('Portrait Photography Session', 'Hands-on session on capturing stunning portraits. Bring your camera or smartphone. Models will be provided for practice.', '2025-12-28 10:00:00', 'Photography Studio', 25, 2);

-- Insert some event registrations
INSERT INTO event_registration (event_id, student_id, registration_time) VALUES
(1, 7, '2025-11-20 10:00:00'),
(1, 8, '2025-11-20 11:30:00'),
(1, 9, '2025-11-21 09:15:00'),
(2, 7, '2025-11-22 14:20:00'),
(2, 10, '2025-11-22 15:45:00'),
(3, 8, '2025-11-23 16:00:00'),
(3, 9, '2025-11-23 16:30:00'),
(3, 11, '2025-11-23 17:00:00'),
(4, 7, '2025-11-24 08:00:00'),
(4, 8, '2025-11-24 08:30:00'),
(4, 12, '2025-11-24 09:00:00'),
(5, 9, '2025-11-25 12:00:00'),
(5, 10, '2025-11-25 12:30:00'),
(5, 13, '2025-11-25 13:00:00');
