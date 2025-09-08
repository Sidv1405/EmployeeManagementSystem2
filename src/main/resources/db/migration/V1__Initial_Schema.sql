-- V1__Initial_Schema.sql

CREATE SCHEMA IF NOT EXISTS employee_management_2;

CREATE TABLE department
(
    id          UUID PRIMARY KEY,
    name        VARCHAR(100) NOT NULL UNIQUE,
    location    VARCHAR(255) NOT NULL,
    description TEXT,
    created_at  TIMESTAMP WITHOUT TIME ZONE NOT NULL,
    updated_at  TIMESTAMP WITHOUT TIME ZONE NOT NULL
);

CREATE TABLE employee
(
    id             UUID PRIMARY KEY,
    full_name      VARCHAR(150) NOT NULL,
    job_title      VARCHAR(255) NOT NULL,
    email          VARCHAR(255) NOT NULL UNIQUE,
    status         VARCHAR(50)  NOT NULL,
    position_level VARCHAR(50)  NOT NULL,
    version        BIGINT       NOT NULL,
    created_at     TIMESTAMP WITHOUT TIME ZONE NOT NULL,
    updated_at     TIMESTAMP WITHOUT TIME ZONE NOT NULL,
    department_id  UUID         NOT NULL,
    CONSTRAINT fk_department FOREIGN KEY (department_id) REFERENCES department (id)
);

CREATE TABLE performance_review
(
    id             UUID PRIMARY KEY,
    reviewer_email VARCHAR(255) NOT NULL,
    feedback       TEXT         NOT NULL,
    rating         INT          NOT NULL,
    deleted        BOOLEAN      NOT NULL DEFAULT FALSE,
    created_at     TIMESTAMP WITHOUT TIME ZONE NOT NULL,
    updated_at     TIMESTAMP WITHOUT TIME ZONE NOT NULL,
    employee_id    UUID         NOT NULL,
    CONSTRAINT fk_employee FOREIGN KEY (employee_id) REFERENCES employee (id)
);