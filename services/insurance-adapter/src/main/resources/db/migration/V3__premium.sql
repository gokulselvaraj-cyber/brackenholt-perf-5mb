CREATE SCHEMA IF NOT EXISTS insurance;

CREATE TABLE insurance.premium (
    id VARCHAR(36) PRIMARY KEY,
    reason_code VARCHAR(40),
    fee_amount NUMERIC(14,2),
    score INTEGER,
    account_id VARCHAR(40),
    created_at TIMESTAMPTZ,
    due_date DATE,
    currency VARCHAR(40),
    note VARCHAR(40),
    amount NUMERIC(14,2),
    reference VARCHAR(40),
    attempts INTEGER,
    rate_percent NUMERIC(6,3),
    product_code VARCHAR(40),
    risk_band VARCHAR(12),
    external_id VARCHAR(40),
    customer_id VARCHAR(40),
    expiry_date DATE,
    active BOOLEAN,
    updated_at TIMESTAMPTZ,
    status VARCHAR(12)
);

CREATE INDEX ix_premium_reason_code ON insurance.premium (reason_code);
CREATE INDEX ix_premium_account_id ON insurance.premium (account_id);
