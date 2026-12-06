CREATE SCHEMA IF NOT EXISTS payroll;

CREATE TABLE payroll.employer (
    id VARCHAR(36) PRIMARY KEY,
    active BOOLEAN,
    fee_amount NUMERIC(14,2),
    reference VARCHAR(40),
    limit_amount NUMERIC(14,2),
    approved_by VARCHAR(40),
    external_id VARCHAR(40),
    effective_date DATE,
    expiry_date DATE,
    amount NUMERIC(14,2),
    created_at TIMESTAMPTZ,
    region VARCHAR(12),
    priority INTEGER,
    rate_percent NUMERIC(6,3),
    term INTEGER,
    score INTEGER,
    account_id VARCHAR(40),
    updated_at TIMESTAMPTZ,
    reason_code VARCHAR(40),
    risk_band VARCHAR(12),
    customer_id VARCHAR(40)
);

CREATE INDEX ix_employer_reference ON payroll.employer (reference);
CREATE INDEX ix_employer_approved_by ON payroll.employer (approved_by);
