CREATE SCHEMA IF NOT EXISTS reconciliation;

CREATE TABLE reconciliation.match_group (
    id VARCHAR(36) PRIMARY KEY,
    priority INTEGER,
    customer_id VARCHAR(40),
    term INTEGER,
    expiry_date DATE,
    rate_percent NUMERIC(6,3),
    due_date DATE,
    created_at TIMESTAMPTZ,
    risk_band VARCHAR(12),
    product_code VARCHAR(40),
    fee_amount NUMERIC(14,2),
    limit_amount NUMERIC(14,2),
    region VARCHAR(12),
    external_id VARCHAR(40),
    status VARCHAR(12),
    effective_date DATE,
    score INTEGER,
    active BOOLEAN,
    currency VARCHAR(40),
    reference VARCHAR(40),
    approved_by VARCHAR(40)
);

CREATE INDEX ix_match_group_customer_id ON reconciliation.match_group (customer_id);
CREATE INDEX ix_match_group_expiry_date ON reconciliation.match_group (expiry_date);
