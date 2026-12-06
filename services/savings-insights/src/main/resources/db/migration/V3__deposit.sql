CREATE SCHEMA IF NOT EXISTS savings;

CREATE TABLE savings.deposit (
    id VARCHAR(36) PRIMARY KEY,
    channel VARCHAR(12),
    account_id VARCHAR(40),
    effective_date DATE,
    external_id VARCHAR(40),
    fee_amount NUMERIC(14,2),
    term INTEGER,
    updated_at TIMESTAMPTZ,
    reference VARCHAR(40),
    active BOOLEAN,
    note VARCHAR(40),
    risk_band VARCHAR(12),
    priority INTEGER,
    expiry_date DATE,
    status VARCHAR(12),
    branch_code VARCHAR(40),
    due_date DATE,
    reason_code VARCHAR(40),
    customer_id VARCHAR(40),
    limit_amount NUMERIC(14,2),
    currency VARCHAR(40)
);

CREATE INDEX ix_deposit_account_id ON savings.deposit (account_id);
CREATE INDEX ix_deposit_effective_date ON savings.deposit (effective_date);
