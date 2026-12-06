CREATE SCHEMA IF NOT EXISTS lending;

CREATE TABLE lending.collateral (
    id VARCHAR(36) PRIMARY KEY,
    channel VARCHAR(12),
    priority INTEGER,
    attempts INTEGER,
    branch_code VARCHAR(40),
    limit_amount NUMERIC(14,2),
    expiry_date DATE,
    term INTEGER,
    account_id VARCHAR(40),
    product_code VARCHAR(40),
    amount NUMERIC(14,2),
    approved_by VARCHAR(40),
    note VARCHAR(40),
    currency VARCHAR(40),
    due_date DATE,
    risk_band VARCHAR(12),
    created_at TIMESTAMPTZ,
    active BOOLEAN,
    score INTEGER,
    external_id VARCHAR(40),
    region VARCHAR(12)
);

CREATE INDEX ix_collateral_branch_code ON lending.collateral (branch_code);
CREATE INDEX ix_collateral_expiry_date ON lending.collateral (expiry_date);
