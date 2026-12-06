CREATE SCHEMA IF NOT EXISTS mortgages;

CREATE TABLE mortgages.product (
    id VARCHAR(36) PRIMARY KEY,
    expiry_date DATE,
    risk_band VARCHAR(12),
    attempts INTEGER,
    currency VARCHAR(40),
    amount NUMERIC(14,2),
    status VARCHAR(12),
    fee_amount NUMERIC(14,2),
    term INTEGER,
    region VARCHAR(12),
    active BOOLEAN,
    channel VARCHAR(12),
    effective_date DATE,
    reference VARCHAR(40),
    approved_by VARCHAR(40),
    updated_at TIMESTAMPTZ,
    due_date DATE,
    score INTEGER,
    created_at TIMESTAMPTZ,
    priority INTEGER,
    note VARCHAR(40)
);

CREATE INDEX ix_product_expiry_date ON mortgages.product (expiry_date);
CREATE INDEX ix_product_currency ON mortgages.product (currency);
