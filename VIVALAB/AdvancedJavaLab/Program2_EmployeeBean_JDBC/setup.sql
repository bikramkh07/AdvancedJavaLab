-- Run this in MySQL before executing the Java program
CREATE DATABASE IF NOT EXISTS employeedb;
USE employeedb;
CREATE TABLE IF NOT EXISTS employees (
    id     INT PRIMARY KEY,
    name   VARCHAR(100) NOT NULL,
    salary DOUBLE NOT NULL
);
