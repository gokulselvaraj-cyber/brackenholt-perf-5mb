CREATE SCHEMA IF NOT EXISTS collections;

CREATE TABLE collections.plan (
    id VARCHAR(36) PRIMARY KEY,
    rate_percent NUMERIC(6,3),
    approved_by VARCHAR(40),
    branch_code VARCHAR(40),
    created_at TIMESTAMPTZ,
    region VARCHAR(12),
    account_id VARCHAR(40),
    currency VARCHAR(40),
    term INTEGER,
    channel VARCHAR(12),
    due_date DATE,
    customer_id VARCHAR(40),
    fee_amount NUMERIC(14,2),
    status VARCHAR(12),
    priority INTEGER,
    active BOOLEAN,
    risk_band VARCHAR(12),
    reference VARCHAR(40),
    note VARCHAR(40),
    reason_code VARCHAR(40),
    updated_at TIMESTAMPTZ
);

CREATE INDEX ix_plan_approved_by ON collections.plan (approved_by);
CREATE INDEX ix_plan_branch_code ON collections.plan (branch_code);
