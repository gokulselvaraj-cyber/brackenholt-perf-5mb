CREATE SCHEMA IF NOT EXISTS fraud;

CREATE TABLE fraud.case_file (
    id VARCHAR(36) PRIMARY KEY,
    approved_by VARCHAR(40),
    account_id VARCHAR(40),
    fee_amount NUMERIC(14,2),
    reference VARCHAR(40),
    amount NUMERIC(14,2),
    rate_percent NUMERIC(6,3),
    updated_at TIMESTAMPTZ,
    due_date DATE,
    status VARCHAR(12),
    limit_amount NUMERIC(14,2),
    customer_id VARCHAR(40),
    attempts INTEGER,
    reason_code VARCHAR(40),
    channel VARCHAR(12),
    currency VARCHAR(40),
    risk_band VARCHAR(12),
    expiry_date DATE,
    product_code VARCHAR(40),
    effective_date DATE,
    term INTEGER
);

CREATE INDEX ix_case_file_approved_by ON fraud.case_file (approved_by);
CREATE INDEX ix_case_file_account_id ON fraud.case_file (account_id);
