CREATE SCHEMA IF NOT EXISTS cards;

CREATE TABLE cards.chargeback (
    id VARCHAR(36) PRIMARY KEY,
    risk_band VARCHAR(12),
    limit_amount NUMERIC(14,2),
    approved_by VARCHAR(40),
    reason_code VARCHAR(40),
    due_date DATE,
    region VARCHAR(12),
    status VARCHAR(12),
    account_id VARCHAR(40),
    currency VARCHAR(40),
    amount NUMERIC(14,2),
    branch_code VARCHAR(40),
    note VARCHAR(40),
    reference VARCHAR(40),
    updated_at TIMESTAMPTZ,
    created_at TIMESTAMPTZ,
    rate_percent NUMERIC(6,3),
    product_code VARCHAR(40),
    channel VARCHAR(12),
    external_id VARCHAR(40),
    term INTEGER
);

CREATE INDEX ix_chargeback_approved_by ON cards.chargeback (approved_by);
CREATE INDEX ix_chargeback_reason_code ON cards.chargeback (reason_code);
