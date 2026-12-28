-- liquibase-formatted-sql
-- changeset arjit.acharya:email_settings-create-1
-- preconditions onFail:CONTINUE onError:HALT
CREATE TABLE email_setting (
      id            INT NOT NULL AUTO_INCREMENT,
      config_key    VARCHAR(100) NOT NULL,
      config_value  VARCHAR(255) NOT NULL,
      description   VARCHAR(500),
      updated_at    TIMESTAMP DEFAULT CURRENT_TIMESTAMP  ON UPDATE CURRENT_TIMESTAMP,
      PRIMARY KEY (id),
      UNIQUE KEY uk_email_config_key (config_key)
);