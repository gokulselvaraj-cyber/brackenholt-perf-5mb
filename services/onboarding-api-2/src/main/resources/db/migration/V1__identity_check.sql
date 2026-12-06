CREATE SCHEMA IF NOT EXISTS onboarding;

CREATE TABLE onboarding.identity_check (
    id VARCHAR(36) PRIMARY KEY,
    created_at TIMESTAMPTZ,
    account_id VARCHAR(40),
    limit_amount NUMERIC(14,2),
    attempts INTEGER,
    term INTEGER,
    approved_by VARCHAR(40),
    due_date DATE,
    status VARCHAR(12),
    fee_amount NUMERIC(14,2),
    updated_at TIMESTAMPTZ,
    score INTEGER,
    region VARCHAR(12),
    reason_code VARCHAR(40),
    product_code VARCHAR(40),
    priority INTEGER,
    reference VARCHAR(40),
    note VARCHAR(40),
    amount NUMERIC(14,2),
    external_id VARCHAR(40),
    currency VARCHAR(40)
);

CREATE INDEX ix_identity_check_account_id ON onboarding.identity_check (account_id);
CREATE INDEX ix_identity_check_approved_by ON onboarding.identity_check (approved_by);
