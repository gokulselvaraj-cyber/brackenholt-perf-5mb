CREATE SCHEMA IF NOT EXISTS lending;

CREATE TABLE lending.credit_decision (
    id VARCHAR(36) PRIMARY KEY,
    active BOOLEAN,
    currency VARCHAR(40),
    approved_by VARCHAR(40),
    branch_code VARCHAR(40),
    region VARCHAR(12),
    rate_percent NUMERIC(6,3),
    attempts INTEGER,
    due_date DATE,
    updated_at TIMESTAMPTZ,
    reference VARCHAR(40),
    amount NUMERIC(14,2),
    term INTEGER,
    note VARCHAR(40),
    risk_band VARCHAR(12),
    account_id VARCHAR(40),
    expiry_date DATE,
    effective_date DATE,
    product_code VARCHAR(40),
    channel VARCHAR(12),
    external_id VARCHAR(40)
);

CREATE INDEX ix_credit_decision_currency ON lending.credit_decision (currency);
CREATE INDEX ix_credit_decision_approved_by ON lending.credit_decision (approved_by);
