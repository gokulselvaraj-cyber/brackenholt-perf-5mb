CREATE SCHEMA IF NOT EXISTS lending;

CREATE TABLE lending.repayment (
    id VARCHAR(36) PRIMARY KEY,
    note VARCHAR(40),
    updated_at TIMESTAMPTZ,
    reason_code VARCHAR(40),
    rate_percent NUMERIC(6,3),
    term INTEGER,
    account_id VARCHAR(40),
    score INTEGER,
    status VARCHAR(12),
    due_date DATE,
    created_at TIMESTAMPTZ,
    limit_amount NUMERIC(14,2),
    approved_by VARCHAR(40),
    channel VARCHAR(12),
    attempts INTEGER,
    region VARCHAR(12),
    product_code VARCHAR(40),
    amount NUMERIC(14,2),
    customer_id VARCHAR(40),
    external_id VARCHAR(40),
    fee_amount NUMERIC(14,2)
);

CREATE INDEX ix_repayment_note ON lending.repayment (note);
CREATE INDEX ix_repayment_reason_code ON lending.repayment (reason_code);
