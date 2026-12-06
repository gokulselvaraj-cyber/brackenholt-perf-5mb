CREATE SCHEMA IF NOT EXISTS reporting;

CREATE TABLE reporting.report (
    id VARCHAR(36) PRIMARY KEY,
    customer_id VARCHAR(40),
    limit_amount NUMERIC(14,2),
    due_date DATE,
    channel VARCHAR(12),
    reason_code VARCHAR(40),
    product_code VARCHAR(40),
    score INTEGER,
    note VARCHAR(40),
    branch_code VARCHAR(40),
    effective_date DATE,
    approved_by VARCHAR(40),
    external_id VARCHAR(40),
    amount NUMERIC(14,2),
    account_id VARCHAR(40),
    fee_amount NUMERIC(14,2),
    reference VARCHAR(40),
    currency VARCHAR(40),
    priority INTEGER,
    term INTEGER,
    updated_at TIMESTAMPTZ
);

CREATE INDEX ix_report_customer_id ON reporting.report (customer_id);
CREATE INDEX ix_report_due_date ON reporting.report (due_date);
