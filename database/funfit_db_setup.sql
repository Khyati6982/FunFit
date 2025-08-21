CREATE DATABASE FunFitDB;
SHOW DATABASES;

USE FunFitDB;

CREATE TABLE Participants (
	id INT AUTO_INCREMENT PRIMARY KEY,
    name VARCHAR(100),
    age INT,
    email VARCHAR(100),
    batchId VARCHAR(50)
);

SHOW TABLES;

CREATE TABLE Batches (
	batchId VARCHAR(50) PRIMARY KEY,
    batchName VARCHAR(100),
    startDate DATE,
    endDate DATE
);

SHOW TABLES;

SET SQL_SAFE_UPDATES = 1;

INSERT INTO Batches (batchId, batchName, startDate, endDate) VALUES
('B001', 'Morning Zumba Basics', '2025-06-10', '2025-08-10'),
('B002', 'Evening Power Zumba', '2025-06-15', '2025-08-20'),
('B003', 'Weekend Advanced Zumba', '2025-07-01', '2025-09-10'),
('B004', 'Cardio Zumba for Beginners', '2025-06-20', '2025-08-25');

SELECT * FROM Batches;

ALTER TABLE Participants AUTO_INCREMENT = 1;

DELETE FROM Participants;

INSERT INTO Participants (name, age, email, batchId) VALUES
('John Doe', 30, 'john.doe@gmail.com', 'B001'),
('Alice Brown', 28, 'alice.brown@yahoo.com', 'B002'), 
('Ethan Carter', 27, 'ethan.carter@outlook.com', 'B003'),
('Sophia Martinez', 31, 'sophia.martinez@icloud.com', 'B004'),
('David Wilson', 29, 'david.wilson@gmail.com', 'B001'),
('Olivia Taylor', 26, 'olivia.taylor@yahoo.com', 'B002'),
('Lucas Johnson', 32, 'lucas.johnson@outlook.com', 'B003'),
('Emma Roberts', 27, 'emma.roberts@icloud.com', 'B004'),
('Noah Anderson', 25, 'noah.anderson@gmail.com', 'B001'),
('Liam Evans', 34, 'liam.evans@yahoo.com', 'B002'),
('Isabella White', 28, 'isabella.white@outlook.com', 'B003'),
('Mason King', 30, 'mason.king@icloud.com', 'B004');


SELECT * FROM Participants;

