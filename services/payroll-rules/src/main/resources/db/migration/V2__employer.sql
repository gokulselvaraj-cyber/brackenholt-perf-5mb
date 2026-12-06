CREATE SCHEMA IF NOT EXISTS payroll;

CREATE TABLE payroll.employer (
    id VARCHAR(36) PRIMARY KEY,
    note VARCHAR(40),
    account_id VARCHAR(40),
    status VARCHAR(12),
    updated_at TIMESTAMPTZ,
    active BOOLEAN,
    priority INTEGER,
    term INTEGER,
    product_code VARCHAR(40),
    score INTEGER,
    customer_id VARCHAR(40),
    fee_amount NUMERIC(14,2),
    branch_code VARCHAR(40),
    effective_date DATE,
    attempts INTEGER,
    reason_code VARCHAR(40),
    rate_percent NUMERIC(6,3),
    amount NUMERIC(14,2),
    expiry_date DATE,
    risk_band VARCHAR(12),
    reference VARCHAR(40)
);

CREATE INDEX ix_employer_note ON payroll.employer (note);
CREATE INDEX ix_employer_account_id ON payroll.employer (account_id);
