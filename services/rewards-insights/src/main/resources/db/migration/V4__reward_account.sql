CREATE SCHEMA IF NOT EXISTS rewards;

CREATE TABLE rewards.reward_account (
    id VARCHAR(36) PRIMARY KEY,
    updated_at TIMESTAMPTZ,
    effective_date DATE,
    active BOOLEAN,
    attempts INTEGER,
    reason_code VARCHAR(40),
    created_at TIMESTAMPTZ,
    customer_id VARCHAR(40),
    amount NUMERIC(14,2),
    approved_by VARCHAR(40),
    due_date DATE,
    risk_band VARCHAR(12),
    term INTEGER,
    note VARCHAR(40),
    region VARCHAR(12),
    limit_amount NUMERIC(14,2),
    reference VARCHAR(40),
    priority INTEGER,
    status VARCHAR(12),
    score INTEGER,
    channel VARCHAR(12)
);

CREATE INDEX ix_reward_account_effective_date ON rewards.reward_account (effective_date);
CREATE INDEX ix_reward_account_reason_code ON rewards.reward_account (reason_code);
