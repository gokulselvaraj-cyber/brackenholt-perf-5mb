CREATE SCHEMA IF NOT EXISTS onboarding;

CREATE TABLE onboarding.referral (
    id VARCHAR(36) PRIMARY KEY,
    product_code VARCHAR(40),
    effective_date DATE,
    customer_id VARCHAR(40),
    region VARCHAR(12),
    score INTEGER,
    account_id VARCHAR(40),
    currency VARCHAR(40),
    updated_at TIMESTAMPTZ,
    expiry_date DATE,
    reason_code VARCHAR(40),
    channel VARCHAR(12),
    branch_code VARCHAR(40),
    risk_band VARCHAR(12),
    created_at TIMESTAMPTZ,
    note VARCHAR(40),
    limit_amount NUMERIC(14,2),
    fee_amount NUMERIC(14,2),
    attempts INTEGER,
    reference VARCHAR(40),
    due_date DATE
);

CREATE INDEX ix_referral_product_code ON onboarding.referral (product_code);
CREATE INDEX ix_referral_effective_date ON onboarding.referral (effective_date);
