CREATE SCHEMA IF NOT EXISTS fraud;

CREATE TABLE fraud.rule (
    id VARCHAR(36) PRIMARY KEY,
    product_code VARCHAR(40),
    active BOOLEAN,
    effective_date DATE,
    reference VARCHAR(40),
    score INTEGER,
    updated_at TIMESTAMPTZ,
    account_id VARCHAR(40),
    external_id VARCHAR(40),
    approved_by VARCHAR(40),
    term INTEGER,
    rate_percent NUMERIC(6,3),
    priority INTEGER,
    created_at TIMESTAMPTZ,
    channel VARCHAR(12),
    attempts INTEGER,
    limit_amount NUMERIC(14,2),
    status VARCHAR(12),
    currency VARCHAR(40),
    due_date DATE,
    fee_amount NUMERIC(14,2)
);

CREATE INDEX ix_rule_product_code ON fraud.rule (product_code);
CREATE INDEX ix_rule_effective_date ON fraud.rule (effective_date);
