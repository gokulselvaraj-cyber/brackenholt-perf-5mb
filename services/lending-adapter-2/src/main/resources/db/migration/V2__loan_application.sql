CREATE SCHEMA IF NOT EXISTS lending;

CREATE TABLE lending.loan_application (
    id VARCHAR(36) PRIMARY KEY,
    approved_by VARCHAR(40),
    active BOOLEAN,
    currency VARCHAR(40),
    amount NUMERIC(14,2),
    rate_percent NUMERIC(6,3),
    limit_amount NUMERIC(14,2),
    channel VARCHAR(12),
    external_id VARCHAR(40),
    risk_band VARCHAR(12),
    expiry_date DATE,
    attempts INTEGER,
    score INTEGER,
    region VARCHAR(12),
    fee_amount NUMERIC(14,2),
    updated_at TIMESTAMPTZ,
    reason_code VARCHAR(40),
    reference VARCHAR(40),
    product_code VARCHAR(40),
    created_at TIMESTAMPTZ,
    status VARCHAR(12)
);

CREATE INDEX ix_loan_application_approved_by ON lending.loan_application (approved_by);
CREATE INDEX ix_loan_application_currency ON lending.loan_application (currency);
