CREATE SCHEMA IF NOT EXISTS mortgages;

CREATE TABLE mortgages.redemption (
    id VARCHAR(36) PRIMARY KEY,
    updated_at TIMESTAMPTZ,
    due_date DATE,
    customer_id VARCHAR(40),
    branch_code VARCHAR(40),
    product_code VARCHAR(40),
    note VARCHAR(40),
    rate_percent NUMERIC(6,3),
    term INTEGER,
    created_at TIMESTAMPTZ,
    score INTEGER,
    risk_band VARCHAR(12),
    account_id VARCHAR(40),
    external_id VARCHAR(40),
    currency VARCHAR(40),
    amount NUMERIC(14,2),
    region VARCHAR(12),
    active BOOLEAN,
    channel VARCHAR(12),
    expiry_date DATE,
    approved_by VARCHAR(40)
);

CREATE INDEX ix_redemption_due_date ON mortgages.redemption (due_date);
CREATE INDEX ix_redemption_customer_id ON mortgages.redemption (customer_id);
