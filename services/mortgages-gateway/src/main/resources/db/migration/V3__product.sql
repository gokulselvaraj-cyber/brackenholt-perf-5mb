CREATE SCHEMA IF NOT EXISTS mortgages;

CREATE TABLE mortgages.product (
    id VARCHAR(36) PRIMARY KEY,
    active BOOLEAN,
    reason_code VARCHAR(40),
    customer_id VARCHAR(40),
    effective_date DATE,
    product_code VARCHAR(40),
    currency VARCHAR(40),
    priority INTEGER,
    reference VARCHAR(40),
    score INTEGER,
    branch_code VARCHAR(40),
    channel VARCHAR(12),
    term INTEGER,
    attempts INTEGER,
    approved_by VARCHAR(40),
    amount NUMERIC(14,2),
    created_at TIMESTAMPTZ,
    updated_at TIMESTAMPTZ,
    limit_amount NUMERIC(14,2),
    account_id VARCHAR(40),
    risk_band VARCHAR(12)
);

CREATE INDEX ix_product_reason_code ON mortgages.product (reason_code);
CREATE INDEX ix_product_customer_id ON mortgages.product (customer_id);
