CREATE SCHEMA IF NOT EXISTS mortgages;

CREATE TABLE mortgages.product (
    id VARCHAR(36) PRIMARY KEY,
    account_id VARCHAR(40),
    currency VARCHAR(40),
    term INTEGER,
    limit_amount NUMERIC(14,2),
    note VARCHAR(40),
    region VARCHAR(12),
    priority INTEGER,
    channel VARCHAR(12),
    created_at TIMESTAMPTZ,
    approved_by VARCHAR(40),
    expiry_date DATE,
    due_date DATE,
    attempts INTEGER,
    updated_at TIMESTAMPTZ,
    score INTEGER,
    status VARCHAR(12),
    customer_id VARCHAR(40),
    risk_band VARCHAR(12),
    active BOOLEAN,
    reference VARCHAR(40)
);

CREATE INDEX ix_product_account_id ON mortgages.product (account_id);
CREATE INDEX ix_product_currency ON mortgages.product (currency);
