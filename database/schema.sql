-- ============================================================
-- Bank Management System - Database Schema
-- Oracle Database (tested on Oracle 21c XE, Service Name: XEPDB1)
-- ============================================================
-- This script creates all tables required to run the project.
-- Run this once on a fresh schema before launching the app.
--
-- Order matters: signup must be created first since signuptwo,
-- signupthree, and bank reference it (directly or indirectly)
-- via foreign keys.
-- ============================================================

-- 1. SIGNUP table â€” basic personal details (Signup.java)
-- Column order matches the positional INSERT in Signup.java:
-- ...city, state, pincode
CREATE TABLE signup(
    formno          VARCHAR2(20) PRIMARY KEY,
    full_name       VARCHAR2(50),
    father_name     VARCHAR2(50),
    dob             VARCHAR2(20),
    gender          VARCHAR2(10),
    email           VARCHAR2(50),
    marital_status  VARCHAR2(20),
    address         VARCHAR2(100),
    city            VARCHAR2(30),
    state           VARCHAR2(30),
    pincode         VARCHAR2(10)
);

-- 2. SIGNUPTWO table â€” KYC / identity details (SignupTwo.java)
CREATE TABLE signuptwo(
    formno            VARCHAR2(20),
    religion          VARCHAR2(20),
    category          VARCHAR2(20),
    income            VARCHAR2(20),
    ednqualification  VARCHAR2(20),
    occupation        VARCHAR2(20),
    pannumber         VARCHAR2(20),
    aadharnumber      VARCHAR2(20),
    seniorcitizen     VARCHAR2(20),
    existingaccount   VARCHAR2(20),
    CONSTRAINT fk_signup2 FOREIGN KEY (formno) REFERENCES signup(formno)
);

-- 3. SIGNUPTHREE table â€” card, PIN, and service preferences (SignupThree.java)
-- pinnumber stores a SHA-256 hash (64 hex characters), not the raw PIN
CREATE TABLE signupthree(
    formno       VARCHAR2(20),
    accounttype  VARCHAR2(50),
    cardnumber   VARCHAR2(20) NOT NULL,
    pinnumber    VARCHAR2(64),
    services     VARCHAR2(100),
    CONSTRAINT fk_signup3 FOREIGN KEY (formno) REFERENCES signup(formno)
);

-- 4. LOGIN table â€” used for authentication (Login.java, PinChange.java)
-- pinnumber stores a SHA-256 hash (64 hex characters), not the raw PIN
CREATE TABLE login(
    formno      VARCHAR2(20),
    cardnumber  VARCHAR2(25) NOT NULL,
    pinnumber   VARCHAR2(64),
    CONSTRAINT pk_login PRIMARY KEY (cardnumber),
    CONSTRAINT unique_card UNIQUE (cardnumber)
);

-- 5. BANK table â€” transaction ledger (Deposit, Withdrawal, FastCash, MiniStatement, BalanceInquiry)
CREATE TABLE bank(
    cardnumber        VARCHAR2(20),
    transaction_date  DATE,
    type              VARCHAR2(20),
    amount            NUMBER(10,2),
    CONSTRAINT fk_bank FOREIGN KEY (cardnumber) REFERENCES login(cardnumber)
);

-- ============================================================
-- Verify all tables were created successfully
-- ============================================================
SELECT table_name FROM user_tables;
