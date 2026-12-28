-- liquibase-formatted-sql
-- changeset arjit.acharya:email_log-create-1
-- preconditions onFail:CONTINUE onError:HALT

CREATE TABLE IF NOT EXISTS email_log (
    id                   INT NOT NULL AUTO_INCREMENT,
    unique_id            VARCHAR(50) NOT NULL,
    customer_id          INT NOT NULL,
    recipient            VARCHAR(255) NOT NULL,
    subject              VARCHAR(255) NOT NULL,
    status               VARCHAR(30) NOT NULL,
    provider_message_id  VARCHAR(255),
    retry_count          INT NOT NULL DEFAULT 0,
    error_message        TEXT,
    next_retry_at        TIMESTAMP NULL,
    last_attempt_at      TIMESTAMP NULL,
    delivered_at         TIMESTAMP NULL,
    created_at           TIMESTAMP NOT NULL DEFAULT CURRENT_TIMESTAMP,
    updated_at           TIMESTAMP  DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP,

    PRIMARY KEY (id),
    UNIQUE KEY uk_email_unique_id (unique_id),
    CONSTRAINT fk_email_logs_customer FOREIGN KEY (customer_id) REFERENCES customer(id)
    );