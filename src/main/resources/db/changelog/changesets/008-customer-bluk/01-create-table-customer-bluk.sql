-- liquibase-formatted-sql
-- changeset arjit.acharya:customer_test-create-1
-- preconditions onFail:CONTINUE onError:HALT

CREATE TABLE IF NOT EXISTS customer_test (
    id                   INT NOT NULL AUTO_INCREMENT,
    unique_id            VARCHAR(50) NOT NULL,
    `name`               VARCHAR(255) NOT NULL,
    email                VARCHAR(255) NOT NULL,
    phone                VARCHAR(30) NOT NULL,
    password             VARCHAR(255) NOT NULL,
    address              VARCHAR(255) NOT NULL,
    gender               VARCHAR(20) NOT NULL,
    date_of_birth        DATE NOT NULL,
    created_at           TIMESTAMP NOT NULL DEFAULT CURRENT_TIMESTAMP,
    updated_at           TIMESTAMP  DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP,

    CONSTRAINT pk_customer PRIMARY KEY (id),
    CONSTRAINT uk_customer_unique_id UNIQUE (unique_id)
    );