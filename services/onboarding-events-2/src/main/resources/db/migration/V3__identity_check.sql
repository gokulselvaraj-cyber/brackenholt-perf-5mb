CREATE SCHEMA IF NOT EXISTS onboarding;

CREATE TABLE onboarding.identity_check (
    id VARCHAR(36) PRIMARY KEY,
    rate_percent NUMERIC(6,3),
    currency VARCHAR(40),
    due_date DATE,
    reason_code VARCHAR(40),
    approved_by VARCHAR(40),
    risk_band VARCHAR(12),
    customer_id VARCHAR(40),
    channel VARCHAR(12),
    attempts INTEGER,
    priority INTEGER,
    reference VARCHAR(40),
    effective_date DATE,
    note VARCHAR(40),
    updated_at TIMESTAMPTZ,
    term INTEGER,
    amount NUMERIC(14,2),
    limit_amount NUMERIC(14,2),
    status VARCHAR(12),
    score INTEGER,
    region VARCHAR(12)
);

CREATE INDEX ix_identity_check_currency ON onboarding.identity_check (currency);
CREATE INDEX ix_identity_check_due_date ON onboarding.identity_check (due_date);
