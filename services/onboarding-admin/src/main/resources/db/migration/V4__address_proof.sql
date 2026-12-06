CREATE SCHEMA IF NOT EXISTS onboarding;

CREATE TABLE onboarding.address_proof (
    id VARCHAR(36) PRIMARY KEY,
    customer_id VARCHAR(40),
    effective_date DATE,
    limit_amount NUMERIC(14,2),
    updated_at TIMESTAMPTZ,
    term INTEGER,
    product_code VARCHAR(40),
    expiry_date DATE,
    region VARCHAR(12),
    active BOOLEAN,
    status VARCHAR(12),
    external_id VARCHAR(40),
    branch_code VARCHAR(40),
    account_id VARCHAR(40),
    risk_band VARCHAR(12),
    due_date DATE,
    score INTEGER,
    amount NUMERIC(14,2),
    note VARCHAR(40),
    channel VARCHAR(12),
    reference VARCHAR(40)
);

CREATE INDEX ix_address_proof_customer_id ON onboarding.address_proof (customer_id);
CREATE INDEX ix_address_proof_effective_date ON onboarding.address_proof (effective_date);
