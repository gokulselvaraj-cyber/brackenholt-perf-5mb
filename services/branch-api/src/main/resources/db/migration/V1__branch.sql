CREATE SCHEMA IF NOT EXISTS branch;

CREATE TABLE branch.branch (
    id VARCHAR(36) PRIMARY KEY,
    created_at TIMESTAMPTZ,
    active BOOLEAN,
    amount NUMERIC(14,2),
    fee_amount NUMERIC(14,2),
    approved_by VARCHAR(40),
    currency VARCHAR(40),
    risk_band VARCHAR(12),
    reference VARCHAR(40),
    priority INTEGER,
    term INTEGER,
    region VARCHAR(12),
    expiry_date DATE,
    limit_amount NUMERIC(14,2),
    updated_at TIMESTAMPTZ,
    score INTEGER,
    note VARCHAR(40),
    due_date DATE,
    effective_date DATE,
    customer_id VARCHAR(40),
    external_id VARCHAR(40)
);

CREATE INDEX ix_branch_approved_by ON branch.branch (approved_by);
CREATE INDEX ix_branch_currency ON branch.branch (currency);
