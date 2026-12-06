CREATE SCHEMA IF NOT EXISTS mortgages;

CREATE TABLE mortgages.mortgage_case (
    id VARCHAR(36) PRIMARY KEY,
    external_id VARCHAR(40),
    amount NUMERIC(14,2),
    channel VARCHAR(12),
    attempts INTEGER,
    rate_percent NUMERIC(6,3),
    account_id VARCHAR(40),
    limit_amount NUMERIC(14,2),
    region VARCHAR(12),
    term INTEGER,
    approved_by VARCHAR(40),
    reason_code VARCHAR(40),
    expiry_date DATE,
    created_at TIMESTAMPTZ,
    risk_band VARCHAR(12),
    currency VARCHAR(40),
    customer_id VARCHAR(40),
    status VARCHAR(12),
    note VARCHAR(40),
    priority INTEGER,
    effective_date DATE
);

CREATE INDEX ix_mortgage_case_external_id ON mortgages.mortgage_case (external_id);
CREATE INDEX ix_mortgage_case_account_id ON mortgages.mortgage_case (account_id);
