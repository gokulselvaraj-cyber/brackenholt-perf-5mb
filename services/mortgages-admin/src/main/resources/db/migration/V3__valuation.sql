CREATE SCHEMA IF NOT EXISTS mortgages;

CREATE TABLE mortgages.valuation (
    id VARCHAR(36) PRIMARY KEY,
    region VARCHAR(12),
    approved_by VARCHAR(40),
    rate_percent NUMERIC(6,3),
    term INTEGER,
    updated_at TIMESTAMPTZ,
    currency VARCHAR(40),
    created_at TIMESTAMPTZ,
    active BOOLEAN,
    status VARCHAR(12),
    external_id VARCHAR(40),
    reason_code VARCHAR(40),
    effective_date DATE,
    priority INTEGER,
    reference VARCHAR(40),
    risk_band VARCHAR(12),
    amount NUMERIC(14,2),
    channel VARCHAR(12),
    customer_id VARCHAR(40),
    account_id VARCHAR(40),
    expiry_date DATE
);

CREATE INDEX ix_valuation_approved_by ON mortgages.valuation (approved_by);
CREATE INDEX ix_valuation_currency ON mortgages.valuation (currency);
