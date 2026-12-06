CREATE SCHEMA IF NOT EXISTS onboarding;

CREATE TABLE onboarding.referral (
    id VARCHAR(36) PRIMARY KEY,
    updated_at TIMESTAMPTZ,
    effective_date DATE,
    limit_amount NUMERIC(14,2),
    branch_code VARCHAR(40),
    account_id VARCHAR(40),
    status VARCHAR(12),
    score INTEGER,
    active BOOLEAN,
    created_at TIMESTAMPTZ,
    reference VARCHAR(40),
    amount NUMERIC(14,2),
    risk_band VARCHAR(12),
    priority INTEGER,
    approved_by VARCHAR(40),
    product_code VARCHAR(40),
    due_date DATE,
    customer_id VARCHAR(40),
    reason_code VARCHAR(40),
    currency VARCHAR(40),
    note VARCHAR(40)
);

CREATE INDEX ix_referral_effective_date ON onboarding.referral (effective_date);
CREATE INDEX ix_referral_branch_code ON onboarding.referral (branch_code);
