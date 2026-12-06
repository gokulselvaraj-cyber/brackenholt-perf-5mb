CREATE SCHEMA IF NOT EXISTS branch;

CREATE TABLE branch.appointment (
    id VARCHAR(36) PRIMARY KEY,
    currency VARCHAR(40),
    rate_percent NUMERIC(6,3),
    risk_band VARCHAR(12),
    product_code VARCHAR(40),
    region VARCHAR(12),
    attempts INTEGER,
    fee_amount NUMERIC(14,2),
    score INTEGER,
    effective_date DATE,
    reason_code VARCHAR(40),
    created_at TIMESTAMPTZ,
    branch_code VARCHAR(40),
    priority INTEGER,
    active BOOLEAN,
    status VARCHAR(12),
    account_id VARCHAR(40),
    channel VARCHAR(12),
    updated_at TIMESTAMPTZ,
    approved_by VARCHAR(40),
    limit_amount NUMERIC(14,2)
);

CREATE INDEX ix_appointment_currency ON branch.appointment (currency);
CREATE INDEX ix_appointment_product_code ON branch.appointment (product_code);
