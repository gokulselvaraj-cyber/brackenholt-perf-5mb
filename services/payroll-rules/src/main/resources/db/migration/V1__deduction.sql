CREATE SCHEMA IF NOT EXISTS payroll;

CREATE TABLE payroll.deduction (
    id VARCHAR(36) PRIMARY KEY,
    approved_by VARCHAR(40),
    score INTEGER,
    created_at TIMESTAMPTZ,
    branch_code VARCHAR(40),
    channel VARCHAR(12),
    account_id VARCHAR(40),
    expiry_date DATE,
    due_date DATE,
    amount NUMERIC(14,2),
    note VARCHAR(40),
    term INTEGER,
    customer_id VARCHAR(40),
    rate_percent NUMERIC(6,3),
    region VARCHAR(12),
    limit_amount NUMERIC(14,2),
    currency VARCHAR(40),
    reason_code VARCHAR(40),
    priority INTEGER,
    attempts INTEGER,
    effective_date DATE
);

CREATE INDEX ix_deduction_approved_by ON payroll.deduction (approved_by);
CREATE INDEX ix_deduction_branch_code ON payroll.deduction (branch_code);
