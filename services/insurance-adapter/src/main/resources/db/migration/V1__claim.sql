CREATE SCHEMA IF NOT EXISTS insurance;

CREATE TABLE insurance.claim (
    id VARCHAR(36) PRIMARY KEY,
    risk_band VARCHAR(12),
    reason_code VARCHAR(40),
    account_id VARCHAR(40),
    product_code VARCHAR(40),
    attempts INTEGER,
    term INTEGER,
    reference VARCHAR(40),
    fee_amount NUMERIC(14,2),
    limit_amount NUMERIC(14,2),
    approved_by VARCHAR(40),
    external_id VARCHAR(40),
    region VARCHAR(12),
    updated_at TIMESTAMPTZ,
    status VARCHAR(12),
    expiry_date DATE,
    currency VARCHAR(40),
    score INTEGER,
    customer_id VARCHAR(40),
    channel VARCHAR(12),
    amount NUMERIC(14,2)
);

CREATE INDEX ix_claim_reason_code ON insurance.claim (reason_code);
CREATE INDEX ix_claim_account_id ON insurance.claim (account_id);
