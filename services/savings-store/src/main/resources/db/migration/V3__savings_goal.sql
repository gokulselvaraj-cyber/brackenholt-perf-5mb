CREATE SCHEMA IF NOT EXISTS savings;

CREATE TABLE savings.savings_goal (
    id VARCHAR(36) PRIMARY KEY,
    term INTEGER,
    reason_code VARCHAR(40),
    account_id VARCHAR(40),
    currency VARCHAR(40),
    region VARCHAR(12),
    customer_id VARCHAR(40),
    status VARCHAR(12),
    updated_at TIMESTAMPTZ,
    external_id VARCHAR(40),
    fee_amount NUMERIC(14,2),
    attempts INTEGER,
    effective_date DATE,
    rate_percent NUMERIC(6,3),
    approved_by VARCHAR(40),
    branch_code VARCHAR(40),
    note VARCHAR(40),
    reference VARCHAR(40),
    product_code VARCHAR(40),
    score INTEGER,
    due_date DATE
);

CREATE INDEX ix_savings_goal_reason_code ON savings.savings_goal (reason_code);
CREATE INDEX ix_savings_goal_account_id ON savings.savings_goal (account_id);
