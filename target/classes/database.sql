-- Database Creation
CREATE DATABASE IF NOT EXISTS job_portal_db;
USE job_portal_db;

-- 1. Users Table
-- Central table for all users (Admin, Employer, JobSeeker)
CREATE TABLE IF NOT EXISTS Users (
    id INT AUTO_INCREMENT PRIMARY KEY,
    name VARCHAR(100) NOT NULL,
    email VARCHAR(100) NOT NULL UNIQUE,
    password VARCHAR(255) NOT NULL,
    role ENUM('JOB_SEEKER', 'EMPLOYER', 'ADMIN') NOT NULL,
    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP
);

-- 2. JobSeekers Table
-- Extending Users table for Job Seekers (1-to-1 relationship)
CREATE TABLE IF NOT EXISTS JobSeekers (
    user_id INT PRIMARY KEY,
    resume_path VARCHAR(255),
    skills TEXT,
    FOREIGN KEY (user_id) REFERENCES Users(id) ON DELETE CASCADE
);

-- 3. Employers Table
-- Extending Users table for Employers (1-to-1 relationship)
CREATE TABLE IF NOT EXISTS Employers (
    user_id INT PRIMARY KEY,
    company_name VARCHAR(100) NOT NULL,
    company_description TEXT,
    FOREIGN KEY (user_id) REFERENCES Users(id) ON DELETE CASCADE
);

-- 4. Jobs Table
-- Stores job postings created by Employers (1-to-Many relationship from Employers)
CREATE TABLE IF NOT EXISTS Jobs (
    id INT AUTO_INCREMENT PRIMARY KEY,
    title VARCHAR(150) NOT NULL,
    description TEXT NOT NULL,
    salary DECIMAL(10, 2),
    location VARCHAR(100),
    employer_id INT NOT NULL,
    status ENUM('OPEN', 'CLOSED') DEFAULT 'OPEN',
    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    FOREIGN KEY (employer_id) REFERENCES Employers(user_id) ON DELETE CASCADE
);

-- 5. Applications Table
-- Stores job applications by Job Seekers (Many-to-Many relationship between JobSeekers and Jobs)
CREATE TABLE IF NOT EXISTS Applications (
    id INT AUTO_INCREMENT PRIMARY KEY,
    job_id INT NOT NULL,
    seeker_id INT NOT NULL,
    status ENUM('PENDING', 'ACCEPTED', 'REJECTED') DEFAULT 'PENDING',
    applied_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    FOREIGN KEY (job_id) REFERENCES Jobs(id) ON DELETE CASCADE,
    FOREIGN KEY (seeker_id) REFERENCES JobSeekers(user_id) ON DELETE CASCADE,
    UNIQUE(job_id, seeker_id) -- A seeker can apply to a specific job only once
);

-- Insert Default Admin User
-- Password is 'admin123' (assuming plaintext for now, will be hashed in application later)
INSERT INTO Users (name, email, password, role) 
VALUES ('System Admin', 'admin@jobportal.com', 'admin123', 'ADMIN')
ON DUPLICATE KEY UPDATE name=name;
