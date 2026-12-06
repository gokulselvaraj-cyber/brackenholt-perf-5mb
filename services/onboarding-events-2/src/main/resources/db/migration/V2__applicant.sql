CREATE SCHEMA IF NOT EXISTS onboarding;

CREATE TABLE onboarding.applicant (
    id VARCHAR(36) PRIMARY KEY,
    approved_by VARCHAR(40),
    attempts INTEGER,
    customer_id VARCHAR(40),
    status VARCHAR(12),
    note VARCHAR(40),
    limit_amount NUMERIC(14,2),
    rate_percent NUMERIC(6,3),
    term INTEGER,
    external_id VARCHAR(40),
    product_code VARCHAR(40),
    reason_code VARCHAR(40),
    amount NUMERIC(14,2),
    channel VARCHAR(12),
    active BOOLEAN,
    created_at TIMESTAMPTZ,
    currency VARCHAR(40),
    risk_band VARCHAR(12),
    due_date DATE,
    score INTEGER,
    fee_amount NUMERIC(14,2)
);

CREATE INDEX ix_applicant_approved_by ON onboarding.applicant (approved_by);
CREATE INDEX ix_applicant_customer_id ON onboarding.applicant (customer_id);
