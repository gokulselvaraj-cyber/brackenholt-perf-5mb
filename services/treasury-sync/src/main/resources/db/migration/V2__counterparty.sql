CREATE SCHEMA IF NOT EXISTS treasury;

CREATE TABLE treasury.counterparty (
    id VARCHAR(36) PRIMARY KEY,
    score INTEGER,
    risk_band VARCHAR(12),
    due_date DATE,
    limit_amount NUMERIC(14,2),
    effective_date DATE,
    note VARCHAR(40),
    approved_by VARCHAR(40),
    currency VARCHAR(40),
    term INTEGER,
    fee_amount NUMERIC(14,2),
    updated_at TIMESTAMPTZ,
    branch_code VARCHAR(40),
    reference VARCHAR(40),
    status VARCHAR(12),
    external_id VARCHAR(40),
    account_id VARCHAR(40),
    active BOOLEAN,
    created_at TIMESTAMPTZ,
    attempts INTEGER,
    region VARCHAR(12)
);

CREATE INDEX ix_counterparty_due_date ON treasury.counterparty (due_date);
CREATE INDEX ix_counterparty_effective_date ON treasury.counterparty (effective_date);
