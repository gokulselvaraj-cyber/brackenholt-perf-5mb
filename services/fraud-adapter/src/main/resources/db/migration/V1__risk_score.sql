CREATE SCHEMA IF NOT EXISTS fraud;

CREATE TABLE fraud.risk_score (
    id VARCHAR(36) PRIMARY KEY,
    updated_at TIMESTAMPTZ,
    created_at TIMESTAMPTZ,
    due_date DATE,
    product_code VARCHAR(40),
    expiry_date DATE,
    customer_id VARCHAR(40),
    amount NUMERIC(14,2),
    limit_amount NUMERIC(14,2),
    note VARCHAR(40),
    branch_code VARCHAR(40),
    term INTEGER,
    reason_code VARCHAR(40),
    rate_percent NUMERIC(6,3),
    attempts INTEGER,
    account_id VARCHAR(40),
    status VARCHAR(12),
    priority INTEGER,
    active BOOLEAN,
    region VARCHAR(12),
    reference VARCHAR(40)
);

CREATE INDEX ix_risk_score_due_date ON fraud.risk_score (due_date);
CREATE INDEX ix_risk_score_product_code ON fraud.risk_score (product_code);
