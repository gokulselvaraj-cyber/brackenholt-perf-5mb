CREATE SCHEMA IF NOT EXISTS reporting;

CREATE TABLE reporting.report (
    id VARCHAR(36) PRIMARY KEY,
    account_id VARCHAR(40),
    branch_code VARCHAR(40),
    reason_code VARCHAR(40),
    priority INTEGER,
    reference VARCHAR(40),
    expiry_date DATE,
    note VARCHAR(40),
    external_id VARCHAR(40),
    channel VARCHAR(12),
    due_date DATE,
    fee_amount NUMERIC(14,2),
    region VARCHAR(12),
    updated_at TIMESTAMPTZ,
    attempts INTEGER,
    product_code VARCHAR(40),
    status VARCHAR(12),
    currency VARCHAR(40),
    risk_band VARCHAR(12),
    score INTEGER,
    effective_date DATE
);

CREATE INDEX ix_report_account_id ON reporting.report (account_id);
CREATE INDEX ix_report_branch_code ON reporting.report (branch_code);
