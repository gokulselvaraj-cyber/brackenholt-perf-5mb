CREATE SCHEMA IF NOT EXISTS payroll;

CREATE TABLE payroll.deduction (
    id VARCHAR(36) PRIMARY KEY,
    risk_band VARCHAR(12),
    active BOOLEAN,
    updated_at TIMESTAMPTZ,
    branch_code VARCHAR(40),
    expiry_date DATE,
    fee_amount NUMERIC(14,2),
    currency VARCHAR(40),
    amount NUMERIC(14,2),
    note VARCHAR(40),
    status VARCHAR(12),
    created_at TIMESTAMPTZ,
    term INTEGER,
    reference VARCHAR(40),
    region VARCHAR(12),
    account_id VARCHAR(40),
    customer_id VARCHAR(40),
    rate_percent NUMERIC(6,3),
    external_id VARCHAR(40),
    priority INTEGER,
    reason_code VARCHAR(40)
);

CREATE INDEX ix_deduction_branch_code ON payroll.deduction (branch_code);
CREATE INDEX ix_deduction_expiry_date ON payroll.deduction (expiry_date);
