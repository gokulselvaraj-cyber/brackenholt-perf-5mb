CREATE SCHEMA IF NOT EXISTS onboarding;

CREATE TABLE onboarding.applicant (
    id VARCHAR(36) PRIMARY KEY,
    score INTEGER,
    priority INTEGER,
    currency VARCHAR(40),
    reference VARCHAR(40),
    risk_band VARCHAR(12),
    expiry_date DATE,
    branch_code VARCHAR(40),
    term INTEGER,
    status VARCHAR(12),
    approved_by VARCHAR(40),
    due_date DATE,
    created_at TIMESTAMPTZ,
    account_id VARCHAR(40),
    product_code VARCHAR(40),
    effective_date DATE,
    limit_amount NUMERIC(14,2),
    amount NUMERIC(14,2),
    channel VARCHAR(12),
    note VARCHAR(40),
    rate_percent NUMERIC(6,3)
);

CREATE INDEX ix_applicant_currency ON onboarding.applicant (currency);
CREATE INDEX ix_applicant_reference ON onboarding.applicant (reference);
