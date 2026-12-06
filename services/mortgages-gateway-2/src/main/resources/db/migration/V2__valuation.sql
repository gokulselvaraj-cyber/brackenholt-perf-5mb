CREATE SCHEMA IF NOT EXISTS mortgages;

CREATE TABLE mortgages.valuation (
    id VARCHAR(36) PRIMARY KEY,
    effective_date DATE,
    attempts INTEGER,
    risk_band VARCHAR(12),
    external_id VARCHAR(40),
    reason_code VARCHAR(40),
    currency VARCHAR(40),
    branch_code VARCHAR(40),
    note VARCHAR(40),
    due_date DATE,
    active BOOLEAN,
    priority INTEGER,
    score INTEGER,
    product_code VARCHAR(40),
    region VARCHAR(12),
    reference VARCHAR(40),
    fee_amount NUMERIC(14,2),
    updated_at TIMESTAMPTZ,
    channel VARCHAR(12),
    customer_id VARCHAR(40),
    amount NUMERIC(14,2)
);

CREATE INDEX ix_valuation_effective_date ON mortgages.valuation (effective_date);
CREATE INDEX ix_valuation_external_id ON mortgages.valuation (external_id);
