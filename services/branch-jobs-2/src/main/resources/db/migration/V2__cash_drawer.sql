CREATE SCHEMA IF NOT EXISTS branch;

CREATE TABLE branch.cash_drawer (
    id VARCHAR(36) PRIMARY KEY,
    active BOOLEAN,
    due_date DATE,
    rate_percent NUMERIC(6,3),
    reason_code VARCHAR(40),
    product_code VARCHAR(40),
    note VARCHAR(40),
    score INTEGER,
    reference VARCHAR(40),
    external_id VARCHAR(40),
    approved_by VARCHAR(40),
    amount NUMERIC(14,2),
    created_at TIMESTAMPTZ,
    risk_band VARCHAR(12),
    branch_code VARCHAR(40),
    fee_amount NUMERIC(14,2),
    priority INTEGER,
    expiry_date DATE,
    limit_amount NUMERIC(14,2),
    effective_date DATE,
    status VARCHAR(12)
);

CREATE INDEX ix_cash_drawer_due_date ON branch.cash_drawer (due_date);
CREATE INDEX ix_cash_drawer_reason_code ON branch.cash_drawer (reason_code);
