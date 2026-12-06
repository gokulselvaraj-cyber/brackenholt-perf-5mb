CREATE SCHEMA IF NOT EXISTS pricing;

CREATE TABLE pricing.discount (
    id VARCHAR(36) PRIMARY KEY,
    risk_band VARCHAR(12),
    active BOOLEAN,
    product_code VARCHAR(40),
    reason_code VARCHAR(40),
    updated_at TIMESTAMPTZ,
    attempts INTEGER,
    customer_id VARCHAR(40),
    rate_percent NUMERIC(6,3),
    amount NUMERIC(14,2),
    currency VARCHAR(40),
    priority INTEGER,
    effective_date DATE,
    term INTEGER,
    score INTEGER,
    account_id VARCHAR(40),
    approved_by VARCHAR(40),
    branch_code VARCHAR(40),
    status VARCHAR(12),
    reference VARCHAR(40),
    due_date DATE
);

CREATE INDEX ix_discount_product_code ON pricing.discount (product_code);
CREATE INDEX ix_discount_reason_code ON pricing.discount (reason_code);
