-- liquibase-formatted-sql
-- changeset arjit.acharya:payment-create-1
-- preconditions onFail:CONTINUE onError:HALT

CREATE TABLE IF NOT EXISTS payment (
                                       id BIGINT NOT NULL AUTO_INCREMENT,
                                       customer_id INT NOT NULL,
                                       balance DECIMAL(12,2) NOT NULL DEFAULT 0.00,
    created_at TIMESTAMP NOT NULL DEFAULT CURRENT_TIMESTAMP,
    updated_at TIMESTAMP NOT NULL DEFAULT CURRENT_TIMESTAMP
    ON UPDATE CURRENT_TIMESTAMP,

    CONSTRAINT pk_payment PRIMARY KEY (id),
    CONSTRAINT uk_payment_customer UNIQUE (customer_id),
    CONSTRAINT fk_payment_customer
    FOREIGN KEY (customer_id)
    REFERENCES customer(id)
    );
