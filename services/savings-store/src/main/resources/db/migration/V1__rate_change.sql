CREATE SCHEMA IF NOT EXISTS savings;

CREATE TABLE savings.rate_change (
    id VARCHAR(36) PRIMARY KEY,
    reason_code VARCHAR(40),
    active BOOLEAN,
    limit_amount NUMERIC(14,2),
    note VARCHAR(40),
    expiry_date DATE,
    region VARCHAR(12),
    product_code VARCHAR(40),
    risk_band VARCHAR(12),
    branch_code VARCHAR(40),
    amount NUMERIC(14,2),
    reference VARCHAR(40),
    channel VARCHAR(12),
    status VARCHAR(12),
    created_at TIMESTAMPTZ,
    customer_id VARCHAR(40),
    due_date DATE,
    account_id VARCHAR(40),
    external_id VARCHAR(40),
    attempts INTEGER,
    effective_date DATE
);

CREATE INDEX ix_rate_change_reason_code ON savings.rate_change (reason_code);
CREATE INDEX ix_rate_change_note ON savings.rate_change (note);
