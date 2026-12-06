CREATE SCHEMA IF NOT EXISTS collections;

CREATE TABLE collections.promise_to_pay (
    id VARCHAR(36) PRIMARY KEY,
    reference VARCHAR(40),
    active BOOLEAN,
    rate_percent NUMERIC(6,3),
    reason_code VARCHAR(40),
    updated_at TIMESTAMPTZ,
    approved_by VARCHAR(40),
    note VARCHAR(40),
    fee_amount NUMERIC(14,2),
    limit_amount NUMERIC(14,2),
    currency VARCHAR(40),
    branch_code VARCHAR(40),
    risk_band VARCHAR(12),
    effective_date DATE,
    channel VARCHAR(12),
    attempts INTEGER,
    external_id VARCHAR(40),
    expiry_date DATE,
    priority INTEGER,
    account_id VARCHAR(40),
    product_code VARCHAR(40)
);

CREATE INDEX ix_promise_to_pay_reference ON collections.promise_to_pay (reference);
CREATE INDEX ix_promise_to_pay_reason_code ON collections.promise_to_pay (reason_code);
