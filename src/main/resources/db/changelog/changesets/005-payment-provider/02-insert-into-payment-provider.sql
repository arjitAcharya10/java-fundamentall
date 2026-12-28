-- liquibase-formatted-sql
-- changeset arjitacharya:payment_provider-create-1
-- preconditions onFail:CONTINUE onError:HALT

INSERT INTO payment_provider
(provider_code, provider_name, enabled, is_default, priority, created_at, updated_at,unique_id)
VALUES
    ('LAXMI_SUNRISE', 'Laxmi Sunrise Bank', TRUE, TRUE, 1, CURRENT_TIMESTAMP, CURRENT_TIMESTAMP,UUID()),
    ('ESEWA', 'eSewa', TRUE, FALSE, 2, CURRENT_TIMESTAMP, CURRENT_TIMESTAMP,UUID()),
    ('KHALTI', 'Khalti', TRUE, FALSE, 3, CURRENT_TIMESTAMP, CURRENT_TIMESTAMP,UUID()),
    ('KUMARI', 'Kumari Bank', TRUE, FALSE, 4, CURRENT_TIMESTAMP, CURRENT_TIMESTAMP,UUID()),
    ('CONNECT_IPS', 'ConnectIPS', TRUE, FALSE, 5, CURRENT_TIMESTAMP, CURRENT_TIMESTAMP,UUID());