CREATE SCHEMA IF NOT EXISTS fraud;

CREATE TABLE fraud.rule (
    id VARCHAR(36) PRIMARY KEY,
    reason_code VARCHAR(40),
    product_code VARCHAR(40),
    currency VARCHAR(40),
    created_at TIMESTAMPTZ,
    limit_amount NUMERIC(14,2),
    channel VARCHAR(12),
    status VARCHAR(12),
    priority INTEGER,
    customer_id VARCHAR(40),
    note VARCHAR(40),
    rate_percent NUMERIC(6,3),
    amount NUMERIC(14,2),
    region VARCHAR(12),
    external_id VARCHAR(40),
    risk_band VARCHAR(12),
    term INTEGER,
    due_date DATE,
    fee_amount NUMERIC(14,2),
    active BOOLEAN,
    effective_date DATE
);

CREATE INDEX ix_rule_reason_code ON fraud.rule (reason_code);
CREATE INDEX ix_rule_product_code ON fraud.rule (product_code);
