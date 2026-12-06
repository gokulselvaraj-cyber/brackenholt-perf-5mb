CREATE SCHEMA IF NOT EXISTS onboarding;

CREATE TABLE onboarding.applicant (
    id VARCHAR(36) PRIMARY KEY,
    updated_at TIMESTAMPTZ,
    attempts INTEGER,
    status VARCHAR(12),
    expiry_date DATE,
    product_code VARCHAR(40),
    active BOOLEAN,
    priority INTEGER,
    currency VARCHAR(40),
    effective_date DATE,
    region VARCHAR(12),
    term INTEGER,
    rate_percent NUMERIC(6,3),
    reason_code VARCHAR(40),
    account_id VARCHAR(40),
    limit_amount NUMERIC(14,2),
    risk_band VARCHAR(12),
    score INTEGER,
    channel VARCHAR(12),
    approved_by VARCHAR(40),
    external_id VARCHAR(40)
);

CREATE INDEX ix_applicant_expiry_date ON onboarding.applicant (expiry_date);
CREATE INDEX ix_applicant_product_code ON onboarding.applicant (product_code);
