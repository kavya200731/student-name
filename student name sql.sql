CREATE DATABASE student_db;

USE student_db;

CREATE TABLE students (
    student_id INT PRIMARY KEY AUTO_INCREMENT,
    student_name VARCHAR(100),
    department VARCHAR(50)
);

INSERT INTO students (student_name, department)
VALUES
('Kavya', 'CSE'),
('Hari', 'ECE'),
('Navya', 'CSE'),
('Kavya', 'CSE'),
('Upesh', 'IT'),
('Hari', 'ECE');

SELECT * FROM students;