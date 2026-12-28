--liquibase formatted sql
--changeset arjit.acharya:customer_test-insert-1

INSERT INTO customer_test (
    unique_id,
    name,
    email,
    phone,
    password,
    address,
    gender,
    date_of_birth
)
WITH RECURSIVE customer_numbers AS (
    SELECT 1 AS n
    UNION ALL
    SELECT n + 1
    FROM customer_numbers
    WHERE n < 100
)
SELECT
    UUID(),
    CONCAT('Customer ', n),
    'acharyaarjit0@gmail.com',
    CONCAT('980000', LPAD(n, 4, '0')),
    'Test@123',
    'Kathmandu, Nepal',
    CASE
        WHEN MOD(n, 2) = 0 THEN 'Male'
        ELSE 'Female'
        END,
    DATE_ADD('1995-01-01', INTERVAL n DAY)
FROM customer_numbers;
