CREATE SCHEMA IF NOT EXISTS insurance;

CREATE TABLE insurance.beneficiary (
    id VARCHAR(36) PRIMARY KEY,
    effective_date DATE,
    product_code VARCHAR(40),
    channel VARCHAR(12),
    external_id VARCHAR(40),
    rate_percent NUMERIC(6,3),
    risk_band VARCHAR(12),
    priority INTEGER,
    account_id VARCHAR(40),
    status VARCHAR(12),
    attempts INTEGER,
    created_at TIMESTAMPTZ,
    reference VARCHAR(40),
    approved_by VARCHAR(40),
    region VARCHAR(12),
    score INTEGER,
    term INTEGER,
    branch_code VARCHAR(40),
    active BOOLEAN,
    expiry_date DATE,
    due_date DATE
);

CREATE INDEX ix_beneficiary_effective_date ON insurance.beneficiary (effective_date);
CREATE INDEX ix_beneficiary_product_code ON insurance.beneficiary (product_code);
