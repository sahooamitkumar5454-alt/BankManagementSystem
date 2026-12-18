# Bank Management System 🏦

A simple console-based Bank Management System built with Java, MySQL & JDBC.

## Features
- Create New Account
- View All Accounts
- Deposit Money
- Withdraw Money
- Check Balance

## Tech Used
- Java
- MySQL
- JDBC
- IntelliJ IDEA

## Database Setup
```sql
CREATE DATABASE bank;
USE bank;
CREATE TABLE accounts (
    account_no INT PRIMARY KEY AUTO_INCREMENT,
    name VARCHAR(50),
    balance DOUBLE
); 
