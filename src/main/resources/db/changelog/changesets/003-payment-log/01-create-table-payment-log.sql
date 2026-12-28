-- liquibase-formatted-sql
-- changeset arjit.acharya:payment_log-create-1
-- preconditions onFail:CONTINUE onError:HALT

CREATE TABLE IF NOT EXISTS payment_log (
                                           id BIGINT NOT NULL AUTO_INCREMENT,
                                           amount DECIMAL(12,2) NOT NULL,
    payment_method VARCHAR(50) NOT NULL,
    transaction_uuid VARCHAR(100) NOT NULL,
    gateway_reference VARCHAR(100) NULL,
    status VARCHAR(30) NOT NULL DEFAULT 'PENDING',
    payment_case VARCHAR(50) NOT NULL,
    created_at TIMESTAMP NOT NULL DEFAULT CURRENT_TIMESTAMP,
    updated_at TIMESTAMP NULL DEFAULT NULL,
    payment_id BIGINT NOT NULL,

    CONSTRAINT uk_payment_log_transaction_uuid   UNIQUE (transaction_uuid),
    CONSTRAINT pk_payment_log PRIMARY KEY (id),
    CONSTRAINT fk_payment_logs
    FOREIGN KEY (payment_id)
    REFERENCES payment(id)
    );

