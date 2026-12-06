CREATE SCHEMA IF NOT EXISTS lending;

CREATE TABLE lending.loan_application (
    id VARCHAR(36) PRIMARY KEY,
    reference VARCHAR(40),
    active BOOLEAN,
    channel VARCHAR(12),
    priority INTEGER,
    currency VARCHAR(40),
    note VARCHAR(40),
    updated_at TIMESTAMPTZ,
    region VARCHAR(12),
    effective_date DATE,
    customer_id VARCHAR(40),
    account_id VARCHAR(40),
    expiry_date DATE,
    amount NUMERIC(14,2),
    reason_code VARCHAR(40),
    external_id VARCHAR(40),
    fee_amount NUMERIC(14,2),
    due_date DATE,
    approved_by VARCHAR(40),
    created_at TIMESTAMPTZ,
    score INTEGER
);

CREATE INDEX ix_loan_application_reference ON lending.loan_application (reference);
CREATE INDEX ix_loan_application_currency ON lending.loan_application (currency);
