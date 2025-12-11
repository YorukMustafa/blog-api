-- -------------------------
-- CATEGORY TABLE DATA
-- -------------------------
INSERT INTO CATEGORY (id, name, description)
VALUES 
(1, 'Technology', 'Tech news, programming, AI, and software industry'),
(2, 'Lifestyle', 'Daily life, habits, motivation, and personal development'),
(3, 'Movies', 'Cinema, film analysis, and reviews'),
(4, 'Science', 'Physics, math, biology, and research topics');

-- -------------------------
-- POST TABLE DATA
-- -------------------------
INSERT INTO POST (id, title, content, created_time, category_id)
VALUES
(1, 'Java Spring Boot Guide', 
 'A complete beginner guide to understanding Spring Boot, REST APIs, and dependency injection.',
 '2025-01-10T10:15:30', 1),

(2, 'Why Clean Code Matters', 
 'Clean code improves maintainability, readability, and long-term project health.',
 '2025-01-12T14:20:10', 1),

(3, 'How to Build Better Habits', 
 'A short guide on building long-term habits using atomic steps and consistency.',
 '2025-01-14T09:45:00', 2),

(4, 'The Dark Knight Movie Review', 
 'A deep analysis of character arcs, cinematography, and themes in The Dark Knight.',
 '2025-01-15T18:22:05', 3),

(5, 'The Beauty of Mathematics', 
 'Mathematics is not just numbers — it explains the universe, nature, and human behavior.',
 '2025-01-16T22:30:40', 4);
