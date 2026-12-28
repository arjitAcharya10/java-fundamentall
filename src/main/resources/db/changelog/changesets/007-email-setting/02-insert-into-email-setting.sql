-- liquibase-formatted-sql
-- changeset arjit.acharya:email_settings-insert-1
-- preconditions onFail:CONTINUE onError:HALT


INSERT INTO email_setting (config_key, config_value, description)
VALUES
    ('MAX_RETRIES', '3', 'Maximum retries after the initial attempt'),
    ('RETRY_DELAY_SECONDS', '60', 'Delay before retrying an email'),
    ('EMAIL_BATCH_SIZE', '50', 'Number of emails processed per batch'),
    ('EMAIL_PROCESSING_ENABLED', 'true', 'Enable or disable email processing');