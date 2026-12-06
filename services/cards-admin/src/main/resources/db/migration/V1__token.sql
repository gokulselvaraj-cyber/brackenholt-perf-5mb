CREATE SCHEMA IF NOT EXISTS cards;

CREATE TABLE cards.token (
    id VARCHAR(36) PRIMARY KEY,
    risk_band VARCHAR(12),
    effective_date DATE,
    product_code VARCHAR(40),
    currency VARCHAR(40),
    active BOOLEAN,
    region VARCHAR(12),
    account_id VARCHAR(40),
    note VARCHAR(40),
    rate_percent NUMERIC(6,3),
    branch_code VARCHAR(40),
    due_date DATE,
    customer_id VARCHAR(40),
    expiry_date DATE,
    updated_at TIMESTAMPTZ,
    reference VARCHAR(40),
    reason_code VARCHAR(40),
    created_at TIMESTAMPTZ,
    priority INTEGER,
    approved_by VARCHAR(40),
    limit_amount NUMERIC(14,2)
);

CREATE INDEX ix_token_effective_date ON cards.token (effective_date);
CREATE INDEX ix_token_product_code ON cards.token (product_code);
