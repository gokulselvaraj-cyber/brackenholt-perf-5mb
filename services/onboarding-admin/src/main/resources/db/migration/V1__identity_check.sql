CREATE SCHEMA IF NOT EXISTS onboarding;

CREATE TABLE onboarding.identity_check (
    id VARCHAR(36) PRIMARY KEY,
    rate_percent NUMERIC(6,3),
    external_id VARCHAR(40),
    currency VARCHAR(40),
    region VARCHAR(12),
    created_at TIMESTAMPTZ,
    branch_code VARCHAR(40),
    term INTEGER,
    status VARCHAR(12),
    due_date DATE,
    amount NUMERIC(14,2),
    customer_id VARCHAR(40),
    expiry_date DATE,
    limit_amount NUMERIC(14,2),
    risk_band VARCHAR(12),
    product_code VARCHAR(40),
    active BOOLEAN,
    effective_date DATE,
    priority INTEGER,
    fee_amount NUMERIC(14,2),
    channel VARCHAR(12)
);

CREATE INDEX ix_identity_check_external_id ON onboarding.identity_check (external_id);
CREATE INDEX ix_identity_check_currency ON onboarding.identity_check (currency);
