CREATE SCHEMA IF NOT EXISTS fraud;

CREATE TABLE fraud.rule (
    id VARCHAR(36) PRIMARY KEY,
    channel VARCHAR(12),
    due_date DATE,
    reason_code VARCHAR(40),
    region VARCHAR(12),
    note VARCHAR(40),
    created_at TIMESTAMPTZ,
    term INTEGER,
    product_code VARCHAR(40),
    expiry_date DATE,
    priority INTEGER,
    reference VARCHAR(40),
    limit_amount NUMERIC(14,2),
    external_id VARCHAR(40),
    customer_id VARCHAR(40),
    amount NUMERIC(14,2),
    fee_amount NUMERIC(14,2),
    currency VARCHAR(40),
    status VARCHAR(12),
    branch_code VARCHAR(40),
    updated_at TIMESTAMPTZ
);

CREATE INDEX ix_rule_due_date ON fraud.rule (due_date);
CREATE INDEX ix_rule_reason_code ON fraud.rule (reason_code);
