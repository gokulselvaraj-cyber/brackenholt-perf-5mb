CREATE SCHEMA IF NOT EXISTS reporting;

CREATE TABLE reporting.schedule (
    id VARCHAR(36) PRIMARY KEY,
    channel VARCHAR(12),
    active BOOLEAN,
    expiry_date DATE,
    approved_by VARCHAR(40),
    note VARCHAR(40),
    updated_at TIMESTAMPTZ,
    reference VARCHAR(40),
    branch_code VARCHAR(40),
    rate_percent NUMERIC(6,3),
    customer_id VARCHAR(40),
    effective_date DATE,
    attempts INTEGER,
    amount NUMERIC(14,2),
    fee_amount NUMERIC(14,2),
    status VARCHAR(12),
    reason_code VARCHAR(40),
    external_id VARCHAR(40),
    created_at TIMESTAMPTZ,
    priority INTEGER,
    account_id VARCHAR(40)
);

CREATE INDEX ix_schedule_expiry_date ON reporting.schedule (expiry_date);
CREATE INDEX ix_schedule_approved_by ON reporting.schedule (approved_by);
