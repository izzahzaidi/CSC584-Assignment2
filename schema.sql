CREATE DATABASE IF NOT EXISTS student_profiles
    CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci;

USE student_profiles;

CREATE TABLE IF NOT EXISTS profiles (
    id          INT AUTO_INCREMENT PRIMARY KEY,
    name        VARCHAR(100) NOT NULL,
    student_id  VARCHAR(20)  NOT NULL UNIQUE,
    program     VARCHAR(100) NOT NULL,
    email       VARCHAR(100) NOT NULL,
    hobbies     VARCHAR(255),
    intro       TEXT         NOT NULL,
    created_at  TIMESTAMP    DEFAULT CURRENT_TIMESTAMP
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4;