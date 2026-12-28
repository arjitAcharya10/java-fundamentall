-- liquibase-formatted-sql
-- changeset arjit.acharya:payment_provider-create-1
-- preconditions onFail:CONTINUE onError:HALT

CREATE TABLE IF NOT EXISTS payment_provider (
    id            BIGINT NOT NULL AUTO_INCREMENT,
    provider_code VARCHAR(50) NOT NULL,
    provider_name VARCHAR(100) NOT NULL,
    enabled       BOOLEAN NOT NULL DEFAULT TRUE,
    is_default    BOOLEAN NOT NULL DEFAULT FALSE,
    priority      INT NOT NULL DEFAULT 1,
    unique_id     VARCHAR(255) NOT NULL UNIQUE,
    created_at    DATETIME NOT NULL,
    updated_at    DATETIME NOT NULL,

    CONSTRAINT pk_payment_provider PRIMARY KEY (id),
    CONSTRAINT uk_payment_provider_code UNIQUE (provider_code)
);