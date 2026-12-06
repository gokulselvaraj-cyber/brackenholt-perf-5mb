CREATE SCHEMA IF NOT EXISTS rewards;

CREATE TABLE rewards.reward_account (
    id VARCHAR(36) PRIMARY KEY,
    note VARCHAR(40),
    due_date DATE,
    branch_code VARCHAR(40),
    risk_band VARCHAR(12),
    rate_percent NUMERIC(6,3),
    updated_at TIMESTAMPTZ,
    fee_amount NUMERIC(14,2),
    status VARCHAR(12),
    expiry_date DATE,
    currency VARCHAR(40),
    score INTEGER,
    channel VARCHAR(12),
    customer_id VARCHAR(40),
    active BOOLEAN,
    region VARCHAR(12),
    external_id VARCHAR(40),
    effective_date DATE,
    priority INTEGER,
    approved_by VARCHAR(40),
    limit_amount NUMERIC(14,2)
);

CREATE INDEX ix_reward_account_note ON rewards.reward_account (note);
CREATE INDEX ix_reward_account_due_date ON rewards.reward_account (due_date);
