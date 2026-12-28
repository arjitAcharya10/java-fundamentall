-- liquibase-formatted-sql
-- changeset arjit.acharya:user_tokens-create-1
-- preconditions onFail:CONTINUE onError:HALT



CREATE TABLE IF NOT EXISTS user_tokens (
                                           id INT NOT NULL AUTO_INCREMENT,
                                           access_token VARCHAR(255) NOT NULL,
    refresh_token VARCHAR(255) NOT NULL,
    logged_out BOOLEAN NOT NULL DEFAULT FALSE,
    customer_id INT NOT NULL,

    created_at TIMESTAMP NOT NULL DEFAULT CURRENT_TIMESTAMP,
    updated_at TIMESTAMP NOT NULL DEFAULT CURRENT_TIMESTAMP
    ON UPDATE CURRENT_TIMESTAMP,

    CONSTRAINT pk_user_tokens PRIMARY KEY (id),
    CONSTRAINT uk_user_tokens_access_token UNIQUE (access_token),
    CONSTRAINT uk_user_tokens_refresh_token UNIQUE (refresh_token),

    CONSTRAINT fk_user_token_customer
    FOREIGN KEY (customer_id)
    REFERENCES customer(id)
    ) ENGINE=InnoDB;

