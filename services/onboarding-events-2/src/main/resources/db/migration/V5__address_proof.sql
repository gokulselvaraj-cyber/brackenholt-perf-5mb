CREATE SCHEMA IF NOT EXISTS onboarding;

CREATE TABLE onboarding.address_proof (
    id VARCHAR(36) PRIMARY KEY,
    active BOOLEAN,
    customer_id VARCHAR(40),
    amount NUMERIC(14,2),
    updated_at TIMESTAMPTZ,
    account_id VARCHAR(40),
    term INTEGER,
    expiry_date DATE,
    external_id VARCHAR(40),
    status VARCHAR(12),
    rate_percent NUMERIC(6,3),
    reason_code VARCHAR(40),
    fee_amount NUMERIC(14,2),
    attempts INTEGER,
    created_at TIMESTAMPTZ,
    limit_amount NUMERIC(14,2),
    priority INTEGER,
    approved_by VARCHAR(40),
    reference VARCHAR(40),
    effective_date DATE,
    product_code VARCHAR(40)
);

CREATE INDEX ix_address_proof_customer_id ON onboarding.address_proof (customer_id);
CREATE INDEX ix_address_proof_account_id ON onboarding.address_proof (account_id);
