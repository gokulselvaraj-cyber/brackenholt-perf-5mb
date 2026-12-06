CREATE SCHEMA IF NOT EXISTS rewards;

CREATE TABLE rewards.redemption (
    id VARCHAR(36) PRIMARY KEY,
    rate_percent NUMERIC(6,3),
    term INTEGER,
    region VARCHAR(12),
    score INTEGER,
    due_date DATE,
    priority INTEGER,
    limit_amount NUMERIC(14,2),
    approved_by VARCHAR(40),
    account_id VARCHAR(40),
    product_code VARCHAR(40),
    status VARCHAR(12),
    active BOOLEAN,
    created_at TIMESTAMPTZ,
    attempts INTEGER,
    customer_id VARCHAR(40),
    external_id VARCHAR(40),
    risk_band VARCHAR(12),
    note VARCHAR(40),
    reason_code VARCHAR(40),
    branch_code VARCHAR(40)
);

CREATE INDEX ix_redemption_due_date ON rewards.redemption (due_date);
CREATE INDEX ix_redemption_approved_by ON rewards.redemption (approved_by);
